package com.example.bank.view;

import com.example.bank.model.*;
import com.example.bank.service.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-transakcje")
@PermitAll
public class MojeTransakcjeView extends VerticalLayout {
    public MojeTransakcjeView(BankService s) {
        Grid<Transakcja> g = new Grid<>(Transakcja.class);
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje transakcje"), Menu.utworz(), g);
    }
}
