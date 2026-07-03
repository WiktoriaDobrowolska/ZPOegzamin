package com.example.bank.view;

import com.example.bank.model.*;
import com.example.bank.service.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(BankService s) {
        Grid<Transakcja> g = new Grid<>(Transakcja.class);
        g.setItems(s.wszystkie());
        add(new H1("Obsługa banku"), Menu.utworz(), new Paragraph("Raport: " + s.raport()), g);
    }
}
