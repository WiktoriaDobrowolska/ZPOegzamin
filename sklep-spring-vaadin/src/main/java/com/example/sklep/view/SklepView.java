package com.example.sklep.view;

import com.example.sklep.model.*;
import com.example.sklep.service.SklepService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.PermitAll;

import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Map;

@Route("")
@PermitAll
public class SklepView extends VerticalLayout {
    public SklepView(SklepService service) {
        Grid<Produkt> grid = new Grid<>(Produkt.class, false);
        grid.addColumn(Produkt::getId).setHeader("ID");
        grid.addColumn(Produkt::getNazwa).setHeader("Produkt");
        grid.addColumn(Produkt::getCena).setHeader("Cena");
        grid.addColumn(Produkt::getStanMagazynowy).setHeader("Stan");
        grid.setItems(service.pobierzProdukty());
        IntegerField ilosc = new IntegerField("Ilość");
        ilosc.setValue(1);
        TextField kupon = new TextField("Kod kuponu");
        Button zamow =
                new Button(
                        "Zamów wybrany produkt",
                        e -> {
                            Produkt p = grid.asSingleSelect().getValue();
                            if (p == null || ilosc.getValue() == null) {
                                Notification.show("Wybierz produkt i ilość");
                                return;
                            }
                            try {
                                String user =
                                        SecurityContextHolder.getContext()
                                                .getAuthentication()
                                                .getName();
                                service.zlozZamowienie(
                                        user,
                                        Map.of(p.getId(), ilosc.getValue()),
                                        kupon.getValue());
                                grid.setItems(service.pobierzProdukty());
                                Notification.show("Zamówienie złożone");
                            } catch (RuntimeException ex) {
                                Notification.show(ex.getMessage());
                            }
                        });
        add(
                new H1("Sklep internetowy"),
                Menu.utworz("", "moje-zamowienia", "obsluga"),
                grid,
                new HorizontalLayout(ilosc, kupon, zamow));
    }
}
