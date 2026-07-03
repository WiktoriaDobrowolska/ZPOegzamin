package com.example.wizyty.controller;

import com.example.wizyty.model.*;
import com.example.wizyty.service.WizytaService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class WizytaRestController {
    private final WizytaService s;

    public WizytaRestController(WizytaService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<Lekarz> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<Wizyta> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<Wizyta> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public Wizyta dodaj(@RequestBody WizytaRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public Wizyta anuluj(@PathVariable Long id) {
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
