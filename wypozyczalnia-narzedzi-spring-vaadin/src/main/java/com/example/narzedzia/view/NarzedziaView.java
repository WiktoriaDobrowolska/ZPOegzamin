package com.example.narzedzia.view;

import com.example.narzedzia.model.Narzedzie;
import com.example.narzedzia.service.NarzedziaService;
import com.vaadin.flow.component.button.*;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;

@Route("")
@PermitAll
public class NarzedziaView extends VerticalLayout {
    public NarzedziaView(NarzedziaService s) {
        DatePicker od = new DatePicker("Od"), doo = new DatePicker("Do");
        od.setValue(LocalDate.now().plusDays(1));
        doo.setValue(LocalDate.now().plusDays(3));
        IntegerField il = new IntegerField("Liczba sztuk");
        il.setMin(1);
        il.setValue(1);
        Grid<Narzedzie> g = new Grid<>(Narzedzie.class, false);
        g.addColumn(Narzedzie::getNazwa).setHeader("Narzędzie");
        g.addColumn(Narzedzie::getLiczbaDostepnych).setHeader("Dostępne");
        g.addColumn(Narzedzie::getCenaJednostkowa).setHeader("Cena");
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
                        "Wypożycz",
                        e -> {
                            Narzedzie z = g.asSingleSelect().getValue();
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
                new H1("Wypożyczalnia narzędzi"),
                Menu.utworz(),
                new HorizontalLayout(od, doo, il, sz, wykonaj),
                g);
    }
}
