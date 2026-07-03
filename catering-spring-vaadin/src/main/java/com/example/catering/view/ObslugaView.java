package com.example.catering.view;

import com.example.catering.model.ZamowienieDiety;
import com.example.catering.service.CateringService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.RolesAllowed;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(CateringService service) {
        Grid<ZamowienieDiety> grid = new Grid<>(ZamowienieDiety.class, false);
        grid.addColumn(ZamowienieDiety::getId).setHeader("ID");
        grid.addColumn(ZamowienieDiety::getNazwaUzytkownika).setHeader("Klient");
        grid.addColumn(z -> z.getDieta().getNazwa()).setHeader("Dieta");
        grid.addColumn(ZamowienieDiety::getCenaKoncowa).setHeader("Cena");
        grid.addColumn(ZamowienieDiety::getStatus).setHeader("Status");
        grid.setItems(service.pobierzWszystkieZamowienia());

        Button anuluj = new Button("Anuluj", event -> {
            ZamowienieDiety wybrane = grid.asSingleSelect().getValue();
            if (wybrane == null) {
                Notification.show("Wybierz zamówienie");
                return;
            }
            service.anuluj(wybrane.getId());
            grid.setItems(service.pobierzWszystkieZamowienia());
        });
        Button usun = new Button("Usuń", event -> {
            ZamowienieDiety wybrane = grid.asSingleSelect().getValue();
            if (wybrane == null) {
                Notification.show("Wybierz zamówienie");
                return;
            }
            service.usun(wybrane.getId());
            grid.setItems(service.pobierzWszystkieZamowienia());
        });

        add(new H1("Obsługa cateringu"),
                Menu.utworz("", "moje-zamowienia", "obsluga"),
                new Paragraph("Przychód aktywnych zamówień: " + service.obliczPrzychod() + " zł"),
                grid,
                new HorizontalLayout(anuluj, usun));
    }
}
