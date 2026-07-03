package com.example.szkola.view;

import com.example.szkola.model.*;
import com.example.szkola.service.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-oceny")
@PermitAll
public class MojeOcenyView extends VerticalLayout {
    public MojeOcenyView(SzkolaService s) {
        var l = s.moje(SecurityContextHolder.getContext().getAuthentication().getName());
        Grid<Ocena> g = new Grid<>(Ocena.class);
        g.setItems(l);
        add(
                new H1("Moje oceny"),
                Menu.utworz(),
                new Paragraph(l.isEmpty() ? "Brak ocen" : "Średnia ważona: " + s.sredniaWazona(l)),
                g);
    }
}
