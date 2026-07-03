package com.example.salon.controller;

import com.example.salon.model.*;
import com.example.salon.service.SalonService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SalonRestController {
    private final SalonService s;

    public SalonRestController(SalonService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<Fryzjer> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<RezerwacjaWizyty> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<RezerwacjaWizyty> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public RezerwacjaWizyty dodaj(@RequestBody RezerwacjaWizytyRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public RezerwacjaWizyty anuluj(@PathVariable Long id) {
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
