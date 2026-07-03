package com.example.restauracja.view;

import com.example.restauracja.model.RezerwacjaStolika;
import com.example.restauracja.service.RestauracjaService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.RolesAllowed;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(RestauracjaService s) {
        Grid<RezerwacjaStolika> g = new Grid<>(RezerwacjaStolika.class, false);
        g.addColumn(RezerwacjaStolika::getId).setHeader("ID");
        g.addColumn(RezerwacjaStolika::getNazwaUzytkownika).setHeader("Klient");
        g.addColumn(RezerwacjaStolika::getStatus).setHeader("Status");
        g.setItems(s.wszystkie());
        Button b =
                new Button(
                        "Anuluj",
                        e -> {
                            RezerwacjaStolika r = g.asSingleSelect().getValue();
                            if (r == null) {
                                Notification.show("Wybierz");
                                return;
                            }
                            s.anuluj(r.getId());
                            g.setItems(s.wszystkie());
                        });
        add(
                new H1("Obsługa restauracji"),
                Menu.utworz("", "moje-rezerwacje", "obsluga"),
                new Paragraph("Obłożenie: " + s.raport()),
                g,
                b);
    }
}
