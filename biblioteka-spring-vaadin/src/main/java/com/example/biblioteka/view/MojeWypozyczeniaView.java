package com.example.biblioteka.view;

import com.example.biblioteka.model.Wypozyczenie;
import com.example.biblioteka.service.BibliotekaService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-wypozyczenia")
@PermitAll
public class MojeWypozyczeniaView extends VerticalLayout {
    public MojeWypozyczeniaView(BibliotekaService s) {
        Grid<Wypozyczenie> g = new Grid<>(Wypozyczenie.class, false);
        g.addColumn(r -> r.getKsiazka().getNazwa()).setHeader("Książka");
        g.addColumn(Wypozyczenie::getDataOd).setHeader("Od");
        g.addColumn(Wypozyczenie::getDataDo).setHeader("Do");
        g.addColumn(Wypozyczenie::getKoszt).setHeader("Koszt");
        g.addColumn(Wypozyczenie::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
