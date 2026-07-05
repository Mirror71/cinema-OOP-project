package com.cinema.common;

/**
 * Anything that can be stored in a {@code Repository} has an identity.
 *
 * <p>OOP concept: <b>Interface</b> + <b>Generics</b>. By describing identity as a
 * tiny contract (instead of a concrete class) any entity can opt in, and our
 * generic repository can stay completely decoupled from concrete types.</p>
 *
 * @param <ID> the type of the identifier (e.g. {@code Long})
 */
public interface Identifiable<ID> {

    ID getId();

    void setId(ID id);
}
