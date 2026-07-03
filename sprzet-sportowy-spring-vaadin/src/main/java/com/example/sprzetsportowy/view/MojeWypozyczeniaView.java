package com.example.sprzetsportowy.view;

import com.example.sprzetsportowy.model.WypozyczenieSprzetu;
import com.example.sprzetsportowy.service.SprzetSportowyService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-wypozyczenia")
@PermitAll
public class MojeWypozyczeniaView extends VerticalLayout {
    public MojeWypozyczeniaView(SprzetSportowyService s) {
        Grid<WypozyczenieSprzetu> g = new Grid<>(WypozyczenieSprzetu.class, false);
        g.addColumn(r -> r.getSprzetSportowy().getNazwa()).setHeader("Sprzęt");
        g.addColumn(WypozyczenieSprzetu::getDataOd).setHeader("Od");
        g.addColumn(WypozyczenieSprzetu::getDataDo).setHeader("Do");
        g.addColumn(WypozyczenieSprzetu::getKoszt).setHeader("Koszt");
        g.addColumn(WypozyczenieSprzetu::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
