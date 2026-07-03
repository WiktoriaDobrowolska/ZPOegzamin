package com.example.autobusy.view;

import com.example.autobusy.model.BiletAutobusowy;
import com.example.autobusy.service.AutobusyService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-bilety")
@PermitAll
public class MojeBiletyView extends VerticalLayout {
    public MojeBiletyView(AutobusyService s) {
        Grid<BiletAutobusowy> g = new Grid<>(BiletAutobusowy.class, false);
        g.addColumn(r -> r.getKursAutobusu().getNazwa()).setHeader("Kurs");
        g.addColumn(BiletAutobusowy::getDataOd).setHeader("Od");
        g.addColumn(BiletAutobusowy::getDataDo).setHeader("Do");
        g.addColumn(BiletAutobusowy::getKoszt).setHeader("Koszt");
        g.addColumn(BiletAutobusowy::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
