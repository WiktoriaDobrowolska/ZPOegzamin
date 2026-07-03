package com.example.schronisko.view;

import com.example.schronisko.model.*;
import com.example.schronisko.service.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(SchroniskoService s) {
        Grid<Adopcja> g = new Grid<>(Adopcja.class);
        g.setItems(s.wszystkie());
        add(new H1("Obsługa adopcji"), Menu.utworz(), new Paragraph("Raport: " + s.raport()), g);
    }
}
