package com.example.salon.view;

import com.example.salon.model.RezerwacjaWizyty;
import com.example.salon.service.SalonService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-wizyty")
@PermitAll
public class MojeWizytyView extends VerticalLayout {
    public MojeWizytyView(SalonService s) {
        Grid<RezerwacjaWizyty> g = new Grid<>(RezerwacjaWizyty.class, false);
        g.addColumn(r -> r.getFryzjer().getNazwa()).setHeader("Fryzjer");
        g.addColumn(RezerwacjaWizyty::getDataOd).setHeader("Od");
        g.addColumn(RezerwacjaWizyty::getDataDo).setHeader("Do");
        g.addColumn(RezerwacjaWizyty::getKoszt).setHeader("Koszt");
        g.addColumn(RezerwacjaWizyty::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
