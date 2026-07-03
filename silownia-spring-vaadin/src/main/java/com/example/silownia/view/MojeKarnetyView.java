package com.example.silownia.view;

import com.example.silownia.model.*;
import com.example.silownia.service.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-karnety")
@PermitAll
public class MojeKarnetyView extends VerticalLayout {
    public MojeKarnetyView(SilowniaService s) {
        Grid<Karnet> g = new Grid<>(Karnet.class);
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje karnety"), Menu.utworz(), g);
    }
}
