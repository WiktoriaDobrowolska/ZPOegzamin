package com.example.magazyn.view;

import com.example.magazyn.model.RuchMagazynowy;
import com.example.magazyn.service.MagazynService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-operacje")
@PermitAll
public class MojeOperacjeView extends VerticalLayout {
    public MojeOperacjeView(MagazynService s) {
        Grid<RuchMagazynowy> g = new Grid<>(RuchMagazynowy.class, false);
        g.addColumn(o -> o.getProdukt().getNazwa()).setHeader("Produkt");
        g.addColumn(RuchMagazynowy::getTyp).setHeader("Typ");
        g.addColumn(RuchMagazynowy::getIlosc).setHeader("Ilość");
        g.addColumn(RuchMagazynowy::getWartosc).setHeader("Wartość");
        g.addColumn(RuchMagazynowy::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
