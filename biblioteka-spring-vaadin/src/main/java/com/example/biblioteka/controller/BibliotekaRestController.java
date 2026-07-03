package com.example.biblioteka.controller;

import com.example.biblioteka.model.*;
import com.example.biblioteka.service.BibliotekaService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class BibliotekaRestController {
    private final BibliotekaService s;

    public BibliotekaRestController(BibliotekaService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<Ksiazka> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<Wypozyczenie> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<Wypozyczenie> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public Wypozyczenie dodaj(@RequestBody WypozyczenieRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public Wypozyczenie anuluj(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/rekordy/{id}")
    public void usun(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport")
    public Map<String, Double> raport() {
        return Map.of("wartoscAktywnych", s.raport());
    }

    private String u() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
