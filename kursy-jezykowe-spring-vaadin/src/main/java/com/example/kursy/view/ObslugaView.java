package com.example.kursy.view;

import com.example.kursy.model.ZapisNaKurs;
import com.example.kursy.service.KursyService;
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
    public ObslugaView(KursyService s) {
        Grid<ZapisNaKurs> g = new Grid<>(ZapisNaKurs.class, false);
        g.addColumn(ZapisNaKurs::getId).setHeader("ID");
        g.addColumn(ZapisNaKurs::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getKursJezykowy().getNazwa()).setHeader("Kurs");
        g.addColumn(ZapisNaKurs::getKoszt).setHeader("Koszt");
        g.addColumn(ZapisNaKurs::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            ZapisNaKurs r = g.asSingleSelect().getValue();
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
                            ZapisNaKurs r = g.asSingleSelect().getValue();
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
