package com.example.catering.controller;

import com.example.catering.model.Dieta;
import com.example.catering.model.ZamowienieDiety;
import com.example.catering.service.CateringService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CateringRestController {
    private final CateringService service;

    public CateringRestController(CateringService service) {
        this.service = service;
    }

    @GetMapping("/diety")
    public List<Dieta> pobierzDiety() {
        return service.pobierzDiety();
    }

    @GetMapping("/zamowienia")
    public List<ZamowienieDiety> pobierzZamowienia() {
        return service.pobierzWszystkieZamowienia();
    }

    @GetMapping("/zamowienia/moje")
    public List<ZamowienieDiety> pobierzMojeZamowienia() {
        return service.pobierzZamowieniaUzytkownika(aktualnyUzytkownik());
    }

    @PostMapping("/zamowienia")
    public ZamowienieDiety zamow(@RequestBody ZamowienieDietyRequest request) {
        return service.utworzZamowienie(
                aktualnyUzytkownik(),
                request.wymaganeKalorie(),
                request.wege(),
                request.bezGlutenu(),
                request.bezLaktozy(),
                request.wykluczoneAlergeny(),
                request.dataOd(),
                request.dataDo()
        );
    }

    @PutMapping("/zamowienia/{id}/anuluj")
    public ZamowienieDiety anuluj(@PathVariable Long id) {
        return service.anuluj(id);
    }

    @DeleteMapping("/zamowienia/{id}")
    public void usun(@PathVariable Long id) {
        service.usun(id);
    }

    @GetMapping("/raport/przychod")
    public Map<String, Double> raportPrzychodu() {
        return service.raportPrzychoduWedlugDiet();
    }

    private String aktualnyUzytkownik() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
