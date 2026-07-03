package com.example.akademik.view;

import com.example.akademik.model.Zakwaterowanie;
import com.example.akademik.service.AkademikService;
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
    public ObslugaView(AkademikService s) {
        Grid<Zakwaterowanie> g = new Grid<>(Zakwaterowanie.class, false);
        g.addColumn(Zakwaterowanie::getId).setHeader("ID");
        g.addColumn(Zakwaterowanie::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getPokoj().getNazwa()).setHeader("Pokój");
        g.addColumn(Zakwaterowanie::getKoszt).setHeader("Koszt");
        g.addColumn(Zakwaterowanie::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            Zakwaterowanie r = g.asSingleSelect().getValue();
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
                            Zakwaterowanie r = g.asSingleSelect().getValue();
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
