package com.example.parking.view;

import com.example.parking.model.RezerwacjaParkingu;
import com.example.parking.service.ParkingService;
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
    public ObslugaView(ParkingService s) {
        Grid<RezerwacjaParkingu> g = new Grid<>(RezerwacjaParkingu.class, false);
        g.addColumn(RezerwacjaParkingu::getId).setHeader("ID");
        g.addColumn(RezerwacjaParkingu::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getStrefaParkingowa().getNazwa()).setHeader("Strefa");
        g.addColumn(RezerwacjaParkingu::getKoszt).setHeader("Koszt");
        g.addColumn(RezerwacjaParkingu::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            RezerwacjaParkingu r = g.asSingleSelect().getValue();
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
                            RezerwacjaParkingu r = g.asSingleSelect().getValue();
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
