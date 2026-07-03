package com.example.narzedzia.view;

import com.example.narzedzia.model.WypozyczenieNarzedzia;
import com.example.narzedzia.service.NarzedziaService;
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
    public ObslugaView(NarzedziaService s) {
        Grid<WypozyczenieNarzedzia> g = new Grid<>(WypozyczenieNarzedzia.class, false);
        g.addColumn(WypozyczenieNarzedzia::getId).setHeader("ID");
        g.addColumn(WypozyczenieNarzedzia::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getNarzedzie().getNazwa()).setHeader("Narzędzie");
        g.addColumn(WypozyczenieNarzedzia::getKoszt).setHeader("Koszt");
        g.addColumn(WypozyczenieNarzedzia::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            WypozyczenieNarzedzia r = g.asSingleSelect().getValue();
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
                            WypozyczenieNarzedzia r = g.asSingleSelect().getValue();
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
