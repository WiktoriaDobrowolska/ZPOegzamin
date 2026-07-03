package com.example.pralnia.view;

import com.example.pralnia.model.ZleceniePrania;
import com.example.pralnia.service.PralniaService;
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
    public ObslugaView(PralniaService s) {
        Grid<ZleceniePrania> g = new Grid<>(ZleceniePrania.class, false);
        g.addColumn(ZleceniePrania::getId).setHeader("ID");
        g.addColumn(ZleceniePrania::getNazwaUzytkownika).setHeader("Użytkownik");
        g.addColumn(r -> r.getUslugaPralnicza().getNazwa()).setHeader("Usługa");
        g.addColumn(ZleceniePrania::getKoszt).setHeader("Koszt");
        g.addColumn(ZleceniePrania::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button a =
                new Button(
                        "Anuluj",
                        e -> {
                            ZleceniePrania r = g.asSingleSelect().getValue();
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
                            ZleceniePrania r = g.asSingleSelect().getValue();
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
