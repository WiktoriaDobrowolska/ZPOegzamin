package com.example.sklep.controller;

import com.example.sklep.model.*;
import com.example.sklep.service.SklepService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SklepRestController {
    private final SklepService service;

    public SklepRestController(SklepService service) {
        this.service = service;
    }

    @GetMapping("/produkty")
    public List<Produkt> produkty() {
        return service.pobierzProdukty();
    }

    @GetMapping("/zamowienia")
    public List<Zamowienie> zamowienia() {
        return service.pobierzZamowienia();
    }

    @GetMapping("/zamowienia/moje")
    public List<Zamowienie> moje() {
        return service.pobierzMoje(user());
    }

    @PostMapping("/zamowienia")
    public Zamowienie zloz(@RequestBody ZamowienieRequest r) {
        return service.zlozZamowienie(user(), r.produkty(), r.kodKuponu());
    }

    @PutMapping("/zamowienia/{id}/anuluj")
    public Zamowienie anuluj(@PathVariable Long id) {
        return service.anuluj(id);
    }

    @DeleteMapping("/zamowienia/{id}")
    public void usun(@PathVariable Long id) {
        service.usun(id);
    }

    @GetMapping("/raport/sprzedaz")
    public double raport() {
        return service.raportSprzedazy();
    }

    private String user() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
