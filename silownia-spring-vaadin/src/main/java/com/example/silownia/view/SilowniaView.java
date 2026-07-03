package com.example.silownia.view;

import com.example.silownia.model.*;
import com.example.silownia.service.*;
import com.vaadin.flow.component.button.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("")
@PermitAll
public class SilowniaView extends VerticalLayout {
    public SilowniaView(SilowniaService s) {
        String u = SecurityContextHolder.getContext().getAuthentication().getName();
        IntegerField dni = new IntegerField("Dni");
        dni.setValue(30);
        IntegerField limit = new IntegerField("Limit wejść");
        limit.setValue(12);
        Grid<Karnet> g = new Grid<>(Karnet.class);
        g.setItems(s.moje(u));
        Button kup =
                new Button(
                        "Kup karnet",
                        e -> {
                            s.kup(u, dni.getValue(), limit.getValue());
                            g.setItems(s.moje(u));
                        });
        Button wejdz =
                new Button(
                        "Zarejestruj wejście",
                        e -> {
                            Karnet k = g.asSingleSelect().getValue();
                            if (k != null) {
                                s.wejdz(k.getId());
                                g.setItems(s.moje(u));
                            }
                        });
        add(new H1("Siłownia"), Menu.utworz(), new HorizontalLayout(dni, limit, kup, wejdz), g);
    }
}
