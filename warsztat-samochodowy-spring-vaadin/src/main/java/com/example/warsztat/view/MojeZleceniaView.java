package com.example.warsztat.view;

import com.example.warsztat.model.ZlecenieNaprawy;
import com.example.warsztat.service.WarsztatService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zlecenia")
@PermitAll
public class MojeZleceniaView extends VerticalLayout {
    public MojeZleceniaView(WarsztatService s) {
        Grid<ZlecenieNaprawy> g = new Grid<>(ZlecenieNaprawy.class, false);
        g.addColumn(r -> r.getStanowiskoSerwisowe().getNazwa()).setHeader("Stanowisko");
        g.addColumn(ZlecenieNaprawy::getDataOd).setHeader("Od");
        g.addColumn(ZlecenieNaprawy::getDataDo).setHeader("Do");
        g.addColumn(ZlecenieNaprawy::getKoszt).setHeader("Koszt");
        g.addColumn(ZlecenieNaprawy::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
