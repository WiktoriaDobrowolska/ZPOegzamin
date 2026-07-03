package com.example.catering.view;

import com.example.catering.model.ZamowienieDiety;
import com.example.catering.service.CateringService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;
import org.springframework.security.core.context.SecurityContextHolder;

@Route("moje-zamowienia")
@PermitAll
public class MojeZamowieniaView extends VerticalLayout {
    public MojeZamowieniaView(CateringService service) {
        String uzytkownik = SecurityContextHolder.getContext().getAuthentication().getName();
        Grid<ZamowienieDiety> grid = new Grid<>(ZamowienieDiety.class, false);
        grid.addColumn(z -> z.getDieta().getNazwa()).setHeader("Dieta");
        grid.addColumn(ZamowienieDiety::getDataOd).setHeader("Od");
        grid.addColumn(ZamowienieDiety::getDataDo).setHeader("Do");
        grid.addColumn(ZamowienieDiety::getCenaKoncowa).setHeader("Cena");
        grid.addColumn(ZamowienieDiety::getStatus).setHeader("Status");
        grid.setItems(service.pobierzZamowieniaUzytkownika(uzytkownik));
        add(new H1("Moje zamówienia"), Menu.utworz("", "moje-zamowienia", "obsluga"), grid);
    }
}
