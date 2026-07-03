package com.example.lotnisko.view;

import com.example.lotnisko.model.Odprawa;
import com.example.lotnisko.service.LotniskoService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-odprawy")
@PermitAll
public class MojeOdprawyView extends VerticalLayout {
    public MojeOdprawyView(LotniskoService s) {
        Grid<Odprawa> g = new Grid<>(Odprawa.class);
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(
                new H1("Odprawy lotniskowe"),
                Menu.utworz("", "moje-odprawy", "obsluga"),
                new Button(
                        "Odśwież",
                        e ->
                                g.setItems(
                                        s.moje(
                                                SecurityContextHolder.getContext()
                                                        .getAuthentication()
                                                        .getName()))),
                g);
    }
}
