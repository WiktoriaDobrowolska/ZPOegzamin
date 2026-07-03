package com.example.wizyty.view;

import com.example.wizyty.model.Wizyta;
import com.example.wizyty.service.WizytaService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-wizyty")
@PermitAll
public class MojeWizytyView extends VerticalLayout {
    public MojeWizytyView(WizytaService s) {
        Grid<Wizyta> g = new Grid<>(Wizyta.class, false);
        g.addColumn(r -> r.getLekarz().getNazwa()).setHeader("Lekarz");
        g.addColumn(Wizyta::getDataOd).setHeader("Od");
        g.addColumn(Wizyta::getDataDo).setHeader("Do");
        g.addColumn(Wizyta::getKoszt).setHeader("Koszt");
        g.addColumn(Wizyta::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
