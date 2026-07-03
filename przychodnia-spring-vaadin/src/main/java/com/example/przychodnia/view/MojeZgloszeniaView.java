package com.example.przychodnia.view;

import com.example.przychodnia.model.ZgloszeniePacjenta;
import com.example.przychodnia.service.PrzychodniaService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.PermitAll;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zgloszenia")
@PermitAll
public class MojeZgloszeniaView extends VerticalLayout {
    public MojeZgloszeniaView(PrzychodniaService s) {
        Grid<ZgloszeniePacjenta> g = new Grid<>(ZgloszeniePacjenta.class, false);
        g.addColumn(ZgloszeniePacjenta::getObjawy).setHeader("Objawy");
        g.addColumn(ZgloszeniePacjenta::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje zgłoszenia"), Menu.utworz("", "moje-zgloszenia", "obsluga"), g);
    }
}
