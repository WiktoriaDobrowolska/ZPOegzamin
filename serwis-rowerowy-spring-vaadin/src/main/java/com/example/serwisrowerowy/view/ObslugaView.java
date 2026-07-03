package com.example.serwisrowerowy.view;

import com.example.serwisrowerowy.model.ZgloszenieSerwisowe;
import com.example.serwisrowerowy.service.SerwisRowerowyService;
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
    public ObslugaView(SerwisRowerowyService s) {
        Grid<ZgloszenieSerwisowe> g = new Grid<>(ZgloszenieSerwisowe.class, false);
        g.addColumn(ZgloszenieSerwisowe::getId).setHeader("ID");
        g.addColumn(ZgloszenieSerwisowe::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getStanowiskoRowerowe().getNazwa()).setHeader("Stanowisko");
        g.addColumn(ZgloszenieSerwisowe::getKoszt).setHeader("Koszt");
        g.addColumn(ZgloszenieSerwisowe::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            ZgloszenieSerwisowe r = g.asSingleSelect().getValue();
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
                            ZgloszenieSerwisowe r = g.asSingleSelect().getValue();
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
