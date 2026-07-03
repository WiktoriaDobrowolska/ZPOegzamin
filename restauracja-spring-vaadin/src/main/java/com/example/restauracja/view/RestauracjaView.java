package com.example.restauracja.view;

import com.example.restauracja.model.Stolik;
import com.example.restauracja.service.RestauracjaService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.PermitAll;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("")
@PermitAll
public class RestauracjaView extends VerticalLayout {
    public RestauracjaView(RestauracjaService s) {
        Grid<Stolik> g = new Grid<>(Stolik.class, false);
        g.addColumn(Stolik::getNumer).setHeader("Stolik");
        g.addColumn(Stolik::getLiczbaMiejsc).setHeader("Miejsca");
        g.setItems(s.stoliki());
        DateTimePicker od = new DateTimePicker("Od"), doo = new DateTimePicker("Do");
        IntegerField os = new IntegerField("Osoby");
        os.setValue(2);
        Button b =
                new Button(
                        "Rezerwuj najmniejszy wolny",
                        e -> {
                            try {
                                s.zarezerwuj(
                                        SecurityContextHolder.getContext()
                                                .getAuthentication()
                                                .getName(),
                                        od.getValue(),
                                        doo.getValue(),
                                        os.getValue());
                                Notification.show("Zarezerwowano");
                            } catch (RuntimeException x) {
                                Notification.show(x.getMessage());
                            }
                        });
        add(
                new H1("Rezerwacja stolików"),
                Menu.utworz("", "moje-rezerwacje", "obsluga"),
                new HorizontalLayout(od, doo, os, b),
                g);
    }
}
