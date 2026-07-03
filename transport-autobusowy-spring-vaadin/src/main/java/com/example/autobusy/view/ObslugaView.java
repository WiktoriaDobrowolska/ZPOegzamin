package com.example.autobusy.view;

import com.example.autobusy.model.BiletAutobusowy;
import com.example.autobusy.service.AutobusyService;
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
    public ObslugaView(AutobusyService s) {
        Grid<BiletAutobusowy> g = new Grid<>(BiletAutobusowy.class, false);
        g.addColumn(BiletAutobusowy::getId).setHeader("ID");
        g.addColumn(BiletAutobusowy::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getKursAutobusu().getNazwa()).setHeader("Kurs");
        g.addColumn(BiletAutobusowy::getKoszt).setHeader("Koszt");
        g.addColumn(BiletAutobusowy::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            BiletAutobusowy r = g.asSingleSelect().getValue();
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
                            BiletAutobusowy r = g.asSingleSelect().getValue();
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
