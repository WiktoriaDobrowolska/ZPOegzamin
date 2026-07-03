package com.example.skleponline.view;

import com.example.skleponline.model.*;
import com.example.skleponline.service.SklepOnlineService;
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
public class SklepOnlineView extends VerticalLayout {
    public SklepOnlineView(SklepOnlineService s) {
        Grid<Produkt> g = new Grid<>(Produkt.class, false);
        g.addColumn(Produkt::getNazwa).setHeader("Produkt");
        g.addColumn(Produkt::getStan).setHeader("Stan");
        g.addColumn(Produkt::getCena).setHeader("Cena");
        g.setItems(s.dostepne());
        IntegerField il = new IntegerField("Ilość");
        il.setValue(1);
        Select<String> typ = new Select<>();
        typ.setLabel("Typ");
        typ.setItems("ZAMOWIENIE");
        typ.setValue("ZAMOWIENIE");
        Button b =
                new Button(
                        "Zamów",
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
        add(new H1("Sklep internetowy"), Menu.utworz(), new HorizontalLayout(typ, il, b), g);
    }
}
