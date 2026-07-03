package com.example.magazyn.view;

import com.example.magazyn.model.*;
import com.example.magazyn.service.MagazynService;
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
public class MagazynView extends VerticalLayout {
    public MagazynView(MagazynService s) {
        Grid<Produkt> g = new Grid<>(Produkt.class, false);
        g.addColumn(Produkt::getNazwa).setHeader("Produkt");
        g.addColumn(Produkt::getStan).setHeader("Stan");
        g.addColumn(Produkt::getCena).setHeader("Cena");
        g.setItems(s.dostepne());
        IntegerField il = new IntegerField("Ilość");
        il.setValue(1);
        Select<String> typ = new Select<>();
        typ.setLabel("Typ");
        typ.setItems("WYDANIE", "PRZYJECIE");
        typ.setValue("WYDANIE");
        Button b =
                new Button(
                        "Zapisz ruch",
                        e -> {
                            Produkt p = g.asSingleSelect().getValue();
                            if (p == null) {
                                Notification.show("Wybierz produkt");
                                return;
                            }
                            try {
                                s.wykonaj(
                                        SecurityContextHolder.getContext()
                                                .getAuthentication()
                                                .getName(),
                                        p.getId(),
                                        typ.getValue(),
                                        il.getValue());
                                g.setItems(s.dostepne());
                                Notification.show("Zapisano");
                            } catch (RuntimeException x) {
                                Notification.show(x.getMessage());
                            }
                        });
        add(new H1("Magazyn"), Menu.utworz(), new HorizontalLayout(typ, il, b), g);
    }
}
