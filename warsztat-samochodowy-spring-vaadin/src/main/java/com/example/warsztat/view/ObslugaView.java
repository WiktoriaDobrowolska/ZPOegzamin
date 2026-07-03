package com.example.warsztat.view;

import com.example.warsztat.model.ZlecenieNaprawy;
import com.example.warsztat.service.WarsztatService;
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
    public ObslugaView(WarsztatService s) {
        Grid<ZlecenieNaprawy> g = new Grid<>(ZlecenieNaprawy.class, false);
        g.addColumn(ZlecenieNaprawy::getId).setHeader("ID");
        g.addColumn(ZlecenieNaprawy::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getStanowiskoSerwisowe().getNazwa()).setHeader("Stanowisko");
        g.addColumn(ZlecenieNaprawy::getKoszt).setHeader("Koszt");
        g.addColumn(ZlecenieNaprawy::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            ZlecenieNaprawy r = g.asSingleSelect().getValue();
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
                            ZlecenieNaprawy r = g.asSingleSelect().getValue();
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
