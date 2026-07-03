package com.example.muzeum.view;

import com.example.muzeum.model.RezerwacjaBiletu;
import com.example.muzeum.service.MuzeumService;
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
    public ObslugaView(MuzeumService s) {
        Grid<RezerwacjaBiletu> g = new Grid<>(RezerwacjaBiletu.class, false);
        g.addColumn(RezerwacjaBiletu::getId).setHeader("ID");
        g.addColumn(RezerwacjaBiletu::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getWystawa().getNazwa()).setHeader("Wystawa");
        g.addColumn(RezerwacjaBiletu::getKoszt).setHeader("Koszt");
        g.addColumn(RezerwacjaBiletu::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            RezerwacjaBiletu r = g.asSingleSelect().getValue();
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
                            RezerwacjaBiletu r = g.asSingleSelect().getValue();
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
