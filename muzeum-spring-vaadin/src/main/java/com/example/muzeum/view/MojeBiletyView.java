package com.example.muzeum.view;

import com.example.muzeum.model.RezerwacjaBiletu;
import com.example.muzeum.service.MuzeumService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-bilety")
@PermitAll
public class MojeBiletyView extends VerticalLayout {
    public MojeBiletyView(MuzeumService s) {
        Grid<RezerwacjaBiletu> g = new Grid<>(RezerwacjaBiletu.class, false);
        g.addColumn(r -> r.getWystawa().getNazwa()).setHeader("Wystawa");
        g.addColumn(RezerwacjaBiletu::getDataOd).setHeader("Od");
        g.addColumn(RezerwacjaBiletu::getDataDo).setHeader("Do");
        g.addColumn(RezerwacjaBiletu::getKoszt).setHeader("Koszt");
        g.addColumn(RezerwacjaBiletu::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
