package com.example.pralnia.view;

import com.example.pralnia.model.ZleceniePrania;
import com.example.pralnia.service.PralniaService;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zlecenia")
@PermitAll
public class MojeZleceniaView extends VerticalLayout {
    public MojeZleceniaView(PralniaService s) {
        Grid<ZleceniePrania> g = new Grid<>(ZleceniePrania.class, false);
        g.addColumn(r -> r.getUslugaPralnicza().getNazwa()).setHeader("Usługa");
        g.addColumn(ZleceniePrania::getDataOd).setHeader("Od");
        g.addColumn(ZleceniePrania::getDataDo).setHeader("Do");
        g.addColumn(ZleceniePrania::getKoszt).setHeader("Koszt");
        g.addColumn(ZleceniePrania::getStatus).setHeader("Status");
        g.setItems(s.moje(SecurityContextHolder.getContext().getAuthentication().getName()));
        add(new H1("Moje dane"), Menu.utworz(), g);
    }
}
