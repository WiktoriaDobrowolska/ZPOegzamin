package com.example.skleponline.controller;

import com.example.skleponline.model.*;
import com.example.skleponline.service.SklepOnlineService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SklepOnlineRestController {
    private final SklepOnlineService s;

    public SklepOnlineRestController(SklepOnlineService s) {
        this.s = s;
    }

    @GetMapping("/produkty")
    public List<Produkt> produkty() {
        return s.dostepne();
    }

    @GetMapping("/operacje")
    public List<Zamowienie> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/operacje/moje")
    public List<Zamowienie> moje() {
        return s.moje(u());
    }

    @PostMapping("/operacje")
    public Zamowienie dodaj(@RequestBody ZamowienieRequest r) {
        return s.wykonaj(u(), r.produktId(), r.typ(), r.ilosc());
    }

    @PutMapping("/operacje/{id}/anuluj")
    public Zamowienie anuluj(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/operacje/{id}")
    public void usun(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport")
    public Map<String, Double> raport() {
        return s.raport();
    }

    private String u() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
