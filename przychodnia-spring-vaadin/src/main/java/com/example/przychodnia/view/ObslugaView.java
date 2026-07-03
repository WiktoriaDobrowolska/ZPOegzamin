package com.example.przychodnia.view;

import com.example.przychodnia.model.ZgloszeniePacjenta;
import com.example.przychodnia.service.PrzychodniaService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.RolesAllowed;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(PrzychodniaService s) {
        Grid<ZgloszeniePacjenta> g = new Grid<>(ZgloszeniePacjenta.class, false);
        g.addColumn(x -> x.getPacjent().getImie()).setHeader("Pacjent");
        g.addColumn(ZgloszeniePacjenta::isPilne).setHeader("Pilne");
        g.addColumn(ZgloszeniePacjenta::getStatus).setHeader("Status");
        g.setItems(s.kolejka(s.wszystkie()));
        Button b =
                new Button(
                        "Weź następnego",
                        e -> {
                            s.wezNastepnego();
                            g.setItems(s.kolejka(s.wszystkie()));
                        });
        add(new H1("Obsługa kolejki"), Menu.utworz("", "moje-zgloszenia", "obsluga"), g, b);
    }
}
