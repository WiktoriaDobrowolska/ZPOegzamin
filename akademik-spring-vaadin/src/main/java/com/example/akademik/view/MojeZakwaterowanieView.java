package com.example.akademik.view;

import com.example.akademik.model.Zakwaterowanie;
import com.example.akademik.service.AkademikService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zakwaterowanie")
@PermitAll
public class MojeZakwaterowanieView extends VerticalLayout {
    public MojeZakwaterowanieView(AkademikService s) {
        Grid<Zakwaterowanie> g = new Grid<>(Zakwaterowanie.class, false);
        g.addColumn(r -> r.getPokoj().getNazwa()).setHeader("Pokój");
        g.addColumn(Zakwaterowanie::getDataOd).setHeader("Od");
        g.addColumn(Zakwaterowanie::getDataDo).setHeader("Do");
        g.addColumn(Zakwaterowanie::getKoszt).setHeader("Koszt");
        g.addColumn(Zakwaterowanie::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
