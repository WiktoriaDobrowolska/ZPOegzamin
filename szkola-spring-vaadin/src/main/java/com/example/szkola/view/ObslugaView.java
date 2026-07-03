package com.example.szkola.view;

import com.example.szkola.model.*;
import com.example.szkola.service.*;
import com.vaadin.flow.component.button.*;
import com.vaadin.flow.component.combobox.*;
import com.vaadin.flow.component.grid.*;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.*;

import jakarta.annotation.security.*;

@Route("obsluga")
@RolesAllowed({"ADMIN", "OBSLUGA"})
public class ObslugaView extends VerticalLayout {
    public ObslugaView(SzkolaService s) {
        ComboBox<Uczen> u = new ComboBox<>("Uczeń", s.uczniowie());
        u.setItemLabelGenerator(Uczen::getImieINazwisko);
        ComboBox<Przedmiot> p = new ComboBox<>("Przedmiot", s.przedmioty());
        p.setItemLabelGenerator(Przedmiot::getNazwa);
        NumberField o = new NumberField("Ocena");
        IntegerField w = new IntegerField("Waga");
        w.setValue(1);
        TextField opis = new TextField("Opis");
        Grid<Ocena> g = new Grid<>(Ocena.class);
        g.setItems(s.wszystkie());
        Button b =
                new Button(
                        "Dodaj ocenę",
                        e -> {
                            s.dodaj(
                                    u.getValue().getId(),
                                    p.getValue().getId(),
                                    o.getValue(),
                                    w.getValue(),
                                    opis.getValue());
                            g.setItems(s.wszystkie());
                        });
        add(
                new H1("Obsługa szkoły"),
                Menu.utworz(),
                new HorizontalLayout(u, p, o, w, opis, b),
                new Paragraph("Raport: " + s.raportSrednich()),
                g);
    }
}
