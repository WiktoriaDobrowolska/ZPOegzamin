package com.example.restauracja.view;

import com.example.restauracja.model.RezerwacjaStolika;
import com.example.restauracja.service.RestauracjaService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.PermitAll;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-rezerwacje")
@PermitAll
public class MojeRezerwacjeView extends VerticalLayout {
    public MojeRezerwacjeView(RestauracjaService s) {
        Grid<RezerwacjaStolika> g = new Grid<>(RezerwacjaStolika.class, false);
        g.addColumn(r -> r.getStolik().getNumer()).setHeader("Stolik");
        g.addColumn(RezerwacjaStolika::getDataOd).setHeader("Od");
        g.addColumn(RezerwacjaStolika::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje rezerwacje"), Menu.utworz("", "moje-rezerwacje", "obsluga"), g);
    }
}
