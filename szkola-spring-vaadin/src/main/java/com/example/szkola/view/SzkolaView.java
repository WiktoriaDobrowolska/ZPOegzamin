package com.example.szkola.view;

import com.example.szkola.model.*;
import com.example.szkola.service.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

@Route("")
@PermitAll
public class SzkolaView extends VerticalLayout {
    public SzkolaView(SzkolaService s) {
        Grid<Przedmiot> g = new Grid<>(Przedmiot.class, false);
        g.addColumn(Przedmiot::getNazwa).setHeader("Przedmiot");
        g.setItems(s.przedmioty());
        add(
                new H1("Szkoła"),
                Menu.utworz(),
                new Paragraph("Oceny są dodawane przez obsługę. Uczeń widzi swoje wyniki."),
                g);
    }
}
