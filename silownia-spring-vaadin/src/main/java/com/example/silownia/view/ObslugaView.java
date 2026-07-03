package com.example.silownia.view;

import com.example.silownia.model.*;
import com.example.silownia.service.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(SilowniaService s) {
        Grid<Karnet> g = new Grid<>(Karnet.class);
        g.setItems(s.wszystkie());
        add(
                new H1("Obsługa siłowni"),
                Menu.utworz(),
                new Paragraph("Aktywne karnety: " + s.raport()),
                g);
    }
}
