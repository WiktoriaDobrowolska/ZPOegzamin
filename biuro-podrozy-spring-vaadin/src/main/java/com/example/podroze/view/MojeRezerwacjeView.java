package com.example.podroze.view;

import com.example.podroze.model.RezerwacjaWycieczki;
import com.example.podroze.service.PodrozeService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-rezerwacje")
@PermitAll
public class MojeRezerwacjeView extends VerticalLayout {
    public MojeRezerwacjeView(PodrozeService s) {
        Grid<RezerwacjaWycieczki> g = new Grid<>(RezerwacjaWycieczki.class, false);
        g.addColumn(r -> r.getWycieczka().getNazwa()).setHeader("Wycieczka");
        g.addColumn(RezerwacjaWycieczki::getDataOd).setHeader("Od");
        g.addColumn(RezerwacjaWycieczki::getDataDo).setHeader("Do");
        g.addColumn(RezerwacjaWycieczki::getKoszt).setHeader("Koszt");
        g.addColumn(RezerwacjaWycieczki::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
