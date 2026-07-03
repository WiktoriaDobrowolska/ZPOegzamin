package com.example.eventy.view;

import com.example.eventy.model.ZapisNaWydarzenie;
import com.example.eventy.service.EventyService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zapisy")
@PermitAll
public class MojeZapisyView extends VerticalLayout {
    public MojeZapisyView(EventyService s) {
        Grid<ZapisNaWydarzenie> g = new Grid<>(ZapisNaWydarzenie.class, false);
        g.addColumn(r -> r.getWydarzenie().getNazwa()).setHeader("Wydarzenie");
        g.addColumn(ZapisNaWydarzenie::getDataOd).setHeader("Od");
        g.addColumn(ZapisNaWydarzenie::getDataDo).setHeader("Do");
        g.addColumn(ZapisNaWydarzenie::getKoszt).setHeader("Koszt");
        g.addColumn(ZapisNaWydarzenie::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
