package com.example.catering.view;

import com.example.catering.model.Dieta;
import com.example.catering.service.CateringService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Set;

@Route("")
@PermitAll
public class CateringView extends VerticalLayout {
    public CateringView(CateringService service) {
        IntegerField kalorie = new IntegerField("Wymagane kalorie");
        kalorie.setValue(1800);
        Checkbox wege = new Checkbox("Wege");
        Checkbox bezGlutenu = new Checkbox("Bez glutenu");
        Checkbox bezLaktozy = new Checkbox("Bez laktozy");
        DatePicker dataOd = new DatePicker("Data od");
        DatePicker dataDo = new DatePicker("Data do");
        Grid<Dieta> grid = new Grid<>(Dieta.class, false);
        grid.addColumn(Dieta::getNazwa).setHeader("Dieta");
        grid.addColumn(Dieta::getKalorie).setHeader("Kalorie");
        grid.addColumn(Dieta::getCenaZaDzien).setHeader("Cena za dzień");
        grid.setItems(service.pobierzDiety());

        Button dopasuj = new Button("Pokaż dopasowane", event -> {
            if (kalorie.getValue() == null) {
                Notification.show("Podaj liczbę kalorii");
                return;
            }
            grid.setItems(service.dopasujDiety(
                    kalorie.getValue(), wege.getValue(), bezGlutenu.getValue(),
                    bezLaktozy.getValue(), Set.of()));
        });

        Button zamow = new Button("Zamów najlepiej dopasowaną dietę", event -> {
            if (kalorie.getValue() == null || dataOd.getValue() == null || dataDo.getValue() == null) {
                Notification.show("Uzupełnij kalorie i daty");
                return;
            }
            try {
                String uzytkownik = SecurityContextHolder.getContext().getAuthentication().getName();
                service.utworzZamowienie(
                        uzytkownik, kalorie.getValue(), wege.getValue(),
                        bezGlutenu.getValue(), bezLaktozy.getValue(), Set.of(),
                        dataOd.getValue(), dataDo.getValue());
                Notification.show("Zamówienie zapisane");
            } catch (RuntimeException exception) {
                Notification.show(exception.getMessage());
            }
        });

        add(new H1("Catering dietetyczny"),
                Menu.utworz("", "moje-zamowienia", "obsluga"),
                new HorizontalLayout(kalorie, wege, bezGlutenu, bezLaktozy),
                new HorizontalLayout(dataOd, dataDo),
                new HorizontalLayout(dopasuj, zamow),
                grid);
    }
}
