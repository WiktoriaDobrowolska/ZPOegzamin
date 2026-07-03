package com.example.bank.view;

import com.example.bank.model.*;
import com.example.bank.service.*;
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
public class BankView extends VerticalLayout {
    public BankView(BankService s) {
        String u = SecurityContextHolder.getContext().getAuthentication().getName();
        Grid<Konto> g = new Grid<>(Konto.class, false);
        g.addColumn(Konto::getNumer).setHeader("Numer");
        g.addColumn(Konto::getSaldo).setHeader("Saldo");
        g.setItems(s.mojeKonta(u));
        Select<String> typ = new Select<>();
        typ.setItems("WPLATA", "WYPLATA");
        typ.setValue("WPLATA");
        NumberField kw = new NumberField("Kwota");
        Button b =
                new Button(
                        "Wykonaj",
                        e -> {
                            Konto k = g.asSingleSelect().getValue();
                            if (k == null) {
                                Notification.show("Wybierz konto");
                                return;
                            }
                            try {
                                s.wykonaj(k.getId(), typ.getValue(), kw.getValue());
                                g.setItems(s.mojeKonta(u));
                            } catch (RuntimeException x) {
                                Notification.show(x.getMessage());
                            }
                        });
        add(new H1("Bank"), Menu.utworz(), new HorizontalLayout(typ, kw, b), g);
    }
}
