package com.example.sklep.view;

import com.example.sklep.model.Zamowienie;
import com.example.sklep.service.SklepService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.PermitAll;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zamowienia")
@PermitAll
public class MojeZamowieniaView extends VerticalLayout {
    public MojeZamowieniaView(SklepService service) {
        Grid<Zamowienie> grid = new Grid<>(Zamowienie.class, false);
        grid.addColumn(Zamowienie::getId).setHeader("ID");
        grid.addColumn(Zamowienie::getCenaKoncowa).setHeader("Cena");
        grid.addColumn(Zamowienie::getStatus).setHeader("Status");
        grid.setItems(
                service.pobierzMoje(
                        SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje zamówienia"), Menu.utworz("", "moje-zamowienia", "obsluga"), grid);
    }
}
