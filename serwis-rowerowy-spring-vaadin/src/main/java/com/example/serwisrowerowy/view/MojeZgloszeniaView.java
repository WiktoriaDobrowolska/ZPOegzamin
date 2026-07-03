package com.example.serwisrowerowy.view;

import com.example.serwisrowerowy.model.ZgloszenieSerwisowe;
import com.example.serwisrowerowy.service.SerwisRowerowyService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zgloszenia")
@PermitAll
public class MojeZgloszeniaView extends VerticalLayout {
    public MojeZgloszeniaView(SerwisRowerowyService s) {
        Grid<ZgloszenieSerwisowe> g = new Grid<>(ZgloszenieSerwisowe.class, false);
        g.addColumn(r -> r.getStanowiskoRowerowe().getNazwa()).setHeader("Stanowisko");
        g.addColumn(ZgloszenieSerwisowe::getDataOd).setHeader("Od");
        g.addColumn(ZgloszenieSerwisowe::getDataDo).setHeader("Do");
        g.addColumn(ZgloszenieSerwisowe::getKoszt).setHeader("Koszt");
        g.addColumn(ZgloszenieSerwisowe::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
