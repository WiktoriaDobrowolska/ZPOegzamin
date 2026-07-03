package com.example.skleponline.view;

import com.example.skleponline.model.Zamowienie;
import com.example.skleponline.service.SklepOnlineService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zamowienia")
@PermitAll
public class MojeZamowieniaView extends VerticalLayout {
    public MojeZamowieniaView(SklepOnlineService s) {
        Grid<Zamowienie> g = new Grid<>(Zamowienie.class, false);
        g.addColumn(o -> o.getProdukt().getNazwa()).setHeader("Produkt");
        g.addColumn(Zamowienie::getTyp).setHeader("Typ");
        g.addColumn(Zamowienie::getIlosc).setHeader("Ilość");
        g.addColumn(Zamowienie::getWartosc).setHeader("Wartość");
        g.addColumn(Zamowienie::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
