package com.example.schronisko.view;

import com.example.schronisko.model.*;
import com.example.schronisko.service.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-adopcje")
@PermitAll
public class MojeAdopcjeView extends VerticalLayout {
    public MojeAdopcjeView(SchroniskoService s) {
        Grid<Adopcja> g = new Grid<>(Adopcja.class);
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje adopcje"), Menu.utworz(), g);
    }
}
