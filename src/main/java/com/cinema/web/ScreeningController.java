package com.cinema.web;

import com.cinema.service.CatalogService;
import com.cinema.web.dto.ScreeningDetailDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Returns the full seat-map for one screening (used by the booking page).
 * OOP concept: <b>Controller</b> (MVC).
 */
@RestController
@RequestMapping("/api/screenings")
public class ScreeningController {

    private final CatalogService catalog;

    public ScreeningController(CatalogService catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/{id}")
    public ScreeningDetailDto get(@PathVariable Long id) {
        return ScreeningDetailDto.from(catalog.getScreening(id));
    }
}
