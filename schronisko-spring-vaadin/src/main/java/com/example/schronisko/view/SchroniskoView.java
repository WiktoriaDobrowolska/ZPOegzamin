package com.example.schronisko.view;

import com.example.schronisko.model.*;
import com.example.schronisko.service.*;
import com.vaadin.flow.component.button.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.select.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("")
@PermitAll
public class SchroniskoView extends VerticalLayout {
    public SchroniskoView(SchroniskoService s) {
        Select<String> r = new Select<>();
        r.setLabel("Rozmiar");
        r.setItems("MALY", "SREDNI", "DUZY");
        r.setValue("MALY");
        IntegerField w = new IntegerField("Maksymalny wiek");
        w.setValue(10);
        Grid<Zwierze> g = new Grid<>(Zwierze.class, false);
        g.addColumn(Zwierze::getImie).setHeader("Imię");
        g.addColumn(Zwierze::getGatunek).setHeader("Gatunek");
        g.addColumn(Zwierze::getRozmiar).setHeader("Rozmiar");
        g.addColumn(Zwierze::getWiek).setHeader("Wiek");
        Button p = new Button("Poleć", e -> g.setItems(s.polecane(r.getValue(), w.getValue())));
        Button a =
                new Button(
                        "Adoptuj",
                        e -> {
                            Zwierze z = g.asSingleSelect().getValue();
                            if (z == null) {
                                Notification.show("Wybierz zwierzę");
                                return;
                            }
                            s.adoptuj(
                                    SecurityContextHolder.getContext()
                                            .getAuthentication()
                                            .getName(),
                                    z.getId(),
                                    r.getValue(),
                                    w.getValue());
                            g.setItems(s.polecane(r.getValue(), w.getValue()));
                        });
        g.setItems(s.polecane(r.getValue(), w.getValue()));
        add(new H1("Schronisko"), Menu.utworz(), new HorizontalLayout(r, w, p, a), g);
    }
}
