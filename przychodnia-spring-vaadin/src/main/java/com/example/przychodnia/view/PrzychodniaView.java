package com.example.przychodnia.view;

import com.example.przychodnia.model.ZgloszeniePacjenta;
import com.example.przychodnia.service.PrzychodniaService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.PermitAll;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("")
@PermitAll
public class PrzychodniaView extends VerticalLayout {
    public PrzychodniaView(PrzychodniaService s) {
        TextField i = new TextField("Imię"), o = new TextField("Objawy");
        IntegerField w = new IntegerField("Wiek");
        Checkbox p = new Checkbox("Pilne");
        Grid<ZgloszeniePacjenta> g = new Grid<>(ZgloszeniePacjenta.class, false);
        g.addColumn(ZgloszeniePacjenta::getObjawy).setHeader("Objawy");
        Button b =
                new Button(
                        "Dodaj zgłoszenie",
                        e -> {
                            s.zglos(
                                    SecurityContextHolder.getContext()
                                            .getAuthentication()
                                            .getName(),
                                    i.getValue(),
                                    w.getValue(),
                                    o.getValue(),
                                    p.getValue());
                            Notification.show("Dodano");
                        });
        add(
                new H1("Kolejka przychodni"),
                Menu.utworz("", "moje-zgloszenia", "obsluga"),
                new HorizontalLayout(i, w, o, p, b),
                g);
    }
}
