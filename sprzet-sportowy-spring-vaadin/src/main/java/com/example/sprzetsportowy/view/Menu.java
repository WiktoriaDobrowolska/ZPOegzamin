package com.example.sprzetsportowy.view;

import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;

public final class Menu {
    private Menu() {}

    public static HorizontalLayout utworz() {
        return new HorizontalLayout(
                new Anchor("/", "Główna"),
                new Anchor("/moje-wypozyczenia", "Moje dane"),
                new Anchor("/obsluga", "Obsługa"),
                new Anchor("/logout", "Wyloguj"));
    }
}
