package com.example.sklep.view;

import com.example.sklep.model.Zamowienie;
import com.example.sklep.service.SklepService;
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
    public ObslugaView(SklepService service) {
        Grid<Zamowienie> grid = new Grid<>(Zamowienie.class, false);
        grid.addColumn(Zamowienie::getId).setHeader("ID");
        grid.addColumn(Zamowienie::getNazwaUzytkownika).setHeader("Klient");
        grid.addColumn(Zamowienie::getCenaKoncowa).setHeader("Cena");
        grid.addColumn(Zamowienie::getStatus).setHeader("Status");
        grid.setItems(service.pobierzZamowienia());
        Button anuluj =
                new Button(
                        "Anuluj",
                        e -> {
                            Zamowienie z = grid.asSingleSelect().getValue();
                            if (z == null) {
                                Notification.show("Wybierz zamówienie");
                                return;
                            }
                            service.anuluj(z.getId());
                            grid.setItems(service.pobierzZamowienia());
                        });
        Button usun =
                new Button(
                        "Usuń",
                        e -> {
                            Zamowienie z = grid.asSingleSelect().getValue();
                            if (z == null) {
                                Notification.show("Wybierz zamówienie");
                                return;
                            }
                            service.usun(z.getId());
                            grid.setItems(service.pobierzZamowienia());
                        });
        add(
                new H1("Obsługa sklepu"),
                Menu.utworz("", "moje-zamowienia", "obsluga"),
                new Paragraph("Sprzedaż aktywnych zamówień: " + service.raportSprzedazy() + " zł"),
                grid,
                new HorizontalLayout(anuluj, usun));
    }
}
