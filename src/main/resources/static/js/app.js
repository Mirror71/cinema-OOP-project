/*
 * Campus Cinema - frontend logic (plain JavaScript, no framework).
 * It only talks to the Java backend over the REST API and draws the result.
 * All the real rules (pricing, availability, totals) live in Java.
 */

const state = {
  app: null,          // { cinemaName, userId, userName, maxSeatsPerBooking }
  movie: null,        // currently opened movie
  screening: null,    // currently opened screening detail (with seats)
  selected: new Map() // label -> seat object
};

// ---------- helpers ----------
const $ = (id) => document.getElementById(id);
const api = async (url, options) => {
  const res = await fetch(url, options);
  const data = await res.json().catch(() => ({}));
  if (!res.ok) throw new Error(data.error || 'Something went wrong');
  return data;
};
const money = (n) => '$' + n.toFixed(2);

function showView(id) {
  ['view-movies', 'view-screenings', 'view-seats', 'view-confirm']
    .forEach(v => $(v).classList.toggle('hidden', v !== id));
  window.scrollTo({ top: 0, behavior: 'smooth' });
}

function toast(msg) {
  const t = $('toast');
  t.textContent = msg;
  t.classList.remove('hidden');
  setTimeout(() => t.classList.add('hidden'), 3000);
}

// ---------- startup ----------
async function init() {
  state.app = await api('/api/app');
  $('cinemaName').textContent = state.app.cinemaName;
  $('userName').textContent = state.app.userName;
  await loadMovies();
}

// ---------- movies ----------
async function loadMovies() {
  const movies = await api('/api/movies');
  const grid = $('movieGrid');
  grid.innerHTML = '';
  movies.forEach(m => {
    const card = document.createElement('button');
    card.className =
      'text-left group rounded-xl overflow-hidden bg-panel border border-white/10 hover:border-gold/60 transition shadow-lg';
    card.onclick = () => openMovie(m);
    card.innerHTML = `
      <div class="aspect-[2/3] overflow-hidden">
        <img src="${m.posterUrl}" alt="${m.title}"
             class="w-full h-full object-cover group-hover:scale-105 transition" />
      </div>
      <div class="p-3">
        <h3 class="font-bold leading-tight">${m.title}</h3>
        <p class="text-xs text-slate-400 mt-1">${m.genre} • ${m.durationMinutes} min</p>
        <p class="text-xs text-gold mt-2">${m.screeningCount} showtime(s)</p>
      </div>`;
    grid.appendChild(card);
  });
  showView('view-movies');
}

function showMovies() { showView('view-movies'); }

// ---------- screenings ----------
async function openMovie(movie) {
  state.movie = movie;
  $('scrTitle').textContent = movie.title;
  $('scrMeta').textContent = `${movie.genre} • ${movie.durationMinutes} min`;
  $('scrDesc').textContent = movie.description;
  const poster = $('scrPoster');
  poster.src = movie.posterUrl;
  poster.classList.remove('hidden');

  const list = await api(`/api/movies/${movie.id}/screenings`);
  const wrap = $('screeningList');
  wrap.innerHTML = '';
  if (list.length === 0) {
    wrap.innerHTML = '<p class="text-slate-400">No showtimes scheduled.</p>';
  }
  list.forEach(s => {
    const card = document.createElement('button');
    card.className =
      'text-left bg-panel border border-white/10 rounded-xl p-4 hover:border-brand transition';
    card.onclick = () => openSeats(s.id);
    card.innerHTML = `
      <p class="font-bold text-lg">${s.startsAt}</p>
      <p class="text-sm text-slate-400">${s.hallName} • ${s.pricing}</p>
      <p class="text-sm mt-2 ${s.availableSeats === 0 ? 'text-brand' : 'text-emerald-400'}">
        ${s.availableSeats} / ${s.capacity} seats free
      </p>`;
    wrap.appendChild(card);
  });
  $('backToScreenings').onclick = () => openMovie(state.movie);
  showView('view-screenings');
}

// ---------- seat picker ----------
const SEAT_COLORS = {
  STANDARD: 'bg-slate-600 hover:bg-slate-500',
  VIP: 'bg-indigo-500 hover:bg-indigo-400',
  PREMIUM: 'bg-gold/90 hover:bg-gold text-ink'
};

async function openSeats(screeningId) {
  const detail = await api(`/api/screenings/${screeningId}`);
  state.screening = detail;
  state.selected.clear();

  $('seatTitle').textContent = detail.movieTitle;
  $('seatMeta').textContent = `${detail.startsAt} • ${detail.hallName} • ${detail.pricing}`;

  // group seats by row
  const rows = {};
  detail.seats.forEach(seat => (rows[seat.row] ||= []).push(seat));

  const map = $('seatMap');
  map.innerHTML = '';
  Object.keys(rows).sort((a, b) => a - b).forEach(rowNo => {
    const rowEl = document.createElement('div');
    rowEl.className = 'flex items-center gap-1.5';
    const tag = document.createElement('span');
    tag.className = 'w-6 text-xs text-slate-500 text-right mr-1';
    tag.textContent = rowNo;
    rowEl.appendChild(tag);

    rows[rowNo].sort((a, b) => a.number - b.number).forEach(seat => {
      const btn = document.createElement('button');
      btn.dataset.label = seat.label;
      btn.title = `${seat.label} • ${seat.type} • ${seat.priceFormatted}`;
      btn.className =
        'seat w-7 h-7 rounded text-[10px] font-bold flex items-center justify-center ' +
        (seat.booked
          ? 'bg-slate-800 border border-slate-700 text-slate-600 cursor-not-allowed'
          : SEAT_COLORS[seat.type]);
      btn.textContent = seat.number;
      btn.disabled = seat.booked;
      if (!seat.booked) btn.onclick = () => toggleSeat(seat, btn);
      rowEl.appendChild(btn);
    });
    map.appendChild(rowEl);
  });

  updateSummary();
  showView('view-seats');
}

function toggleSeat(seat, btn) {
  if (state.selected.has(seat.label)) {
    state.selected.delete(seat.label);
    btn.classList.remove('ring-2', 'ring-white', 'bg-brand');
    btn.classList.add(...SEAT_COLORS[seat.type].split(' '));
  } else {
    if (state.selected.size >= state.app.maxSeatsPerBooking) {
      toast(`You can book at most ${state.app.maxSeatsPerBooking} seats`);
      return;
    }
    state.selected.set(seat.label, seat);
    btn.classList.remove(...SEAT_COLORS[seat.type].split(' '));
    btn.classList.add('bg-brand', 'ring-2', 'ring-white');
  }
  updateSummary();
}

function updateSummary() {
  let total = 0;
  state.selected.forEach(s => (total += s.price));
  $('selCount').textContent = state.selected.size;
  $('selTotal').textContent = money(total);
  $('confirmBtn').disabled = state.selected.size === 0;
}

// ---------- booking ----------
async function confirmBooking() {
  const seats = [...state.selected.keys()];
  try {
    const booking = await api('/api/bookings', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        screeningId: state.screening.id,
        userId: state.app.userId,
        seats
      })
    });
    $('cfId').textContent = '#' + booking.id;
    $('cfMovie').textContent = booking.movieTitle;
    $('cfWhen').textContent = booking.startsAt;
    $('cfHall').textContent = booking.hallName;
    $('cfSeats').textContent = booking.seats.join(', ');
    $('cfTotal').textContent = booking.totalFormatted;
    showView('view-confirm');
  } catch (e) {
    toast(e.message);
  }
}

init().catch(e => toast('Failed to load: ' + e.message));
