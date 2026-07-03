package com.example.parking.view;

import com.example.parking.model.RezerwacjaParkingu;
import com.example.parking.service.ParkingService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-rezerwacje")
@PermitAll
public class MojeRezerwacjeView extends VerticalLayout {
    public MojeRezerwacjeView(ParkingService s) {
        Grid<RezerwacjaParkingu> g = new Grid<>(RezerwacjaParkingu.class, false);
        g.addColumn(r -> r.getStrefaParkingowa().getNazwa()).setHeader("Strefa");
        g.addColumn(RezerwacjaParkingu::getDataOd).setHeader("Od");
        g.addColumn(RezerwacjaParkingu::getDataDo).setHeader("Do");
        g.addColumn(RezerwacjaParkingu::getKoszt).setHeader("Koszt");
        g.addColumn(RezerwacjaParkingu::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
