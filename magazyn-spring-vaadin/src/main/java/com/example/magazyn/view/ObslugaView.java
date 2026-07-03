package com.example.magazyn.view;

import com.example.magazyn.model.RuchMagazynowy;
import com.example.magazyn.service.MagazynService;
import com.vaadin.flow.component.button.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(MagazynService s) {
        Grid<RuchMagazynowy> g = new Grid<>(RuchMagazynowy.class);
        g.setItems(s.wszystkie());
        Button b =
                new Button(
                        "Anuluj",
                        e -> {
                            RuchMagazynowy o = g.asSingleSelect().getValue();
                            if (o != null) {
                                s.anuluj(o.getId());
                                g.setItems(s.wszystkie());
                            }
                        });
        add(new H1("Obsługa"), Menu.utworz(), new Paragraph("Raport: " + s.raport()), g, b);
    }
}
