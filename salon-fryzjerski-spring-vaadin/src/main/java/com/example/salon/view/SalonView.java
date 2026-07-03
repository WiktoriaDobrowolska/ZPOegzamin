package com.example.salon.view;

import com.example.salon.model.Fryzjer;
import com.example.salon.service.SalonService;
import com.vaadin.flow.component.button.*;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;

@Route("")
@PermitAll
public class SalonView extends VerticalLayout {
    public SalonView(SalonService s) {
        DateTimePicker od = new DateTimePicker("Od"), doo = new DateTimePicker("Do");
        od.setValue(LocalDateTime.now().plusHours(1));
        doo.setValue(LocalDateTime.now().plusHours(2));
        IntegerField il = new IntegerField("Liczba osób");
        il.setMin(1);
        il.setValue(1);
        Grid<Fryzjer> g = new Grid<>(Fryzjer.class, false);
        g.addColumn(Fryzjer::getNazwa).setHeader("Fryzjer");
        g.addColumn(Fryzjer::getLiczbaDostepnych).setHeader("Dostępne");
        g.addColumn(Fryzjer::getCenaJednostkowa).setHeader("Cena");
        Button sz =
                new Button(
                        "Pokaż dostępne",
                        e -> {
                            try {
                                g.setItems(
                                        s.dostepne(od.getValue(), doo.getValue(), il.getValue()));
                            } catch (RuntimeException x) {
                                Notification.show(x.getMessage());
                            }
                        });
        Button wykonaj =
                new Button(
                        "Zarezerwuj wizytę",
                        e -> {
                            Fryzjer z = g.asSingleSelect().getValue();
                            if (z == null) {
                                Notification.show("Wybierz rekord");
                                return;
                            }
                            try {
                                s.utworz(
                                        SecurityContextHolder.getContext()
                                                .getAuthentication()
                                                .getName(),
                                        z.getId(),
                                        od.getValue(),
                                        doo.getValue(),
                                        il.getValue());
                                Notification.show("Zapisano");
                                g.setItems(
                                        s.dostepne(od.getValue(), doo.getValue(), il.getValue()));
                            } catch (RuntimeException x) {
                                Notification.show(x.getMessage());
                            }
                        });
        g.setItems(s.wszystkieZasoby());
        add(
                new H1("Salon fryzjerski"),
                Menu.utworz(),
                new HorizontalLayout(od, doo, il, sz, wykonaj),
                g);
    }
}
