package com.example.sprzetsportowy.controller;

import com.example.sprzetsportowy.model.*;
import com.example.sprzetsportowy.service.SprzetSportowyService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SprzetSportowyRestController {
    private final SprzetSportowyService s;

    public SprzetSportowyRestController(SprzetSportowyService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<SprzetSportowy> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<WypozyczenieSprzetu> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<WypozyczenieSprzetu> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public WypozyczenieSprzetu dodaj(@RequestBody WypozyczenieSprzetuRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public WypozyczenieSprzetu anuluj(@PathVariable Long id) {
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
