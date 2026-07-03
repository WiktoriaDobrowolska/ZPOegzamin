package com.example.lotnisko.view;

import com.example.lotnisko.model.Odprawa;
import com.example.lotnisko.service.LotniskoService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.*;

@Route("")
@PermitAll
public class LotniskoView extends VerticalLayout {
    public LotniskoView(LotniskoService s) {
        Grid<Odprawa> g = new Grid<>(Odprawa.class);
        g.setItems(s.wszystkie());
        add(
                new H1("Odprawy lotniskowe"),
                Menu.utworz("", "moje-odprawy", "obsluga"),
                new Button("Odśwież", e -> g.setItems(s.wszystkie())),
                g);
    }
}
