package com.example.podroze.view;

import com.example.podroze.model.RezerwacjaWycieczki;
import com.example.podroze.service.PodrozeService;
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
    public ObslugaView(PodrozeService s) {
        Grid<RezerwacjaWycieczki> g = new Grid<>(RezerwacjaWycieczki.class, false);
        g.addColumn(RezerwacjaWycieczki::getId).setHeader("ID");
        g.addColumn(RezerwacjaWycieczki::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getWycieczka().getNazwa()).setHeader("Wycieczka");
        g.addColumn(RezerwacjaWycieczki::getKoszt).setHeader("Koszt");
        g.addColumn(RezerwacjaWycieczki::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            RezerwacjaWycieczki r = g.asSingleSelect().getValue();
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
                            RezerwacjaWycieczki r = g.asSingleSelect().getValue();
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
