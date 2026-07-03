package com.example.sprzetsportowy.view;

import com.example.sprzetsportowy.model.WypozyczenieSprzetu;
import com.example.sprzetsportowy.service.SprzetSportowyService;
import com.vaadin.flow.component.button.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(SprzetSportowyService s) {
        Grid<WypozyczenieSprzetu> g = new Grid<>(WypozyczenieSprzetu.class, false);
        g.addColumn(WypozyczenieSprzetu::getId).setHeader("ID");
        g.addColumn(WypozyczenieSprzetu::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getSprzetSportowy().getNazwa()).setHeader("Sprzęt");
        g.addColumn(WypozyczenieSprzetu::getKoszt).setHeader("Koszt");
        g.addColumn(WypozyczenieSprzetu::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            WypozyczenieSprzetu r = g.asSingleSelect().getValue();
                            if (r == null) {
                                Notification.show("Wybierz rekord");
                                return;
                            }
                            s.anuluj(r.getId());
                            g.setItems(s.wszystkie());
                        });
        Button u =
                new Button(
                        "Usuń",
                        e -> {
                            WypozyczenieSprzetu r = g.asSingleSelect().getValue();
                            if (r != null) {
                                s.usun(r.getId());
                                g.setItems(s.wszystkie());
                            }
                        });
        add(
                new H1("Obsługa"),
                Menu.utworz(),
                new Paragraph("Wartość aktywnych: " + s.raport()),
                g,
                a,
                u);
    }
}
