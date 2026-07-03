package com.example.narzedzia.view;

import com.example.narzedzia.model.WypozyczenieNarzedzia;
import com.example.narzedzia.service.NarzedziaService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-wypozyczenia")
@PermitAll
public class MojeWypozyczeniaView extends VerticalLayout {
    public MojeWypozyczeniaView(NarzedziaService s) {
        Grid<WypozyczenieNarzedzia> g = new Grid<>(WypozyczenieNarzedzia.class, false);
        g.addColumn(r -> r.getNarzedzie().getNazwa()).setHeader("Narzędzie");
        g.addColumn(WypozyczenieNarzedzia::getDataOd).setHeader("Od");
        g.addColumn(WypozyczenieNarzedzia::getDataDo).setHeader("Do");
        g.addColumn(WypozyczenieNarzedzia::getKoszt).setHeader("Koszt");
        g.addColumn(WypozyczenieNarzedzia::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
