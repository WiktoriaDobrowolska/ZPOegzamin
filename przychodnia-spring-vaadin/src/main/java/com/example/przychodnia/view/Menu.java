package com.example.przychodnia.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public final class Menu {
    private Menu() {
    }

    public static HorizontalLayout utworz(String glowny, String moje, String obsluga) {
        return new HorizontalLayout(
                new Button("Strona główna", e -> UI.getCurrent().navigate(glowny)),
                new Button("Moje dane", e -> UI.getCurrent().navigate(moje)),
                new Button("Panel obsługi", e -> UI.getCurrent().navigate(obsluga)),
                new Button("Wyloguj", e -> UI.getCurrent().getPage().setLocation("/logout"))
        );
    }
}
