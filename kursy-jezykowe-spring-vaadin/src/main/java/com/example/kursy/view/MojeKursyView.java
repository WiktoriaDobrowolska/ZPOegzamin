package com.example.kursy.view;

import com.example.kursy.model.ZapisNaKurs;
import com.example.kursy.service.KursyService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-kursy")
@PermitAll
public class MojeKursyView extends VerticalLayout {
    public MojeKursyView(KursyService s) {
        Grid<ZapisNaKurs> g = new Grid<>(ZapisNaKurs.class, false);
        g.addColumn(r -> r.getKursJezykowy().getNazwa()).setHeader("Kurs");
        g.addColumn(ZapisNaKurs::getDataOd).setHeader("Od");
        g.addColumn(ZapisNaKurs::getDataDo).setHeader("Do");
        g.addColumn(ZapisNaKurs::getKoszt).setHeader("Koszt");
        g.addColumn(ZapisNaKurs::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
