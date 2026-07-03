package com.example.podroze.controller;

import com.example.podroze.model.*;
import com.example.podroze.service.PodrozeService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class PodrozeRestController {
    private final PodrozeService s;

    public PodrozeRestController(PodrozeService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<Wycieczka> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<RezerwacjaWycieczki> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<RezerwacjaWycieczki> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public RezerwacjaWycieczki dodaj(@RequestBody RezerwacjaWycieczkiRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public RezerwacjaWycieczki anuluj(@PathVariable Long id) {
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
