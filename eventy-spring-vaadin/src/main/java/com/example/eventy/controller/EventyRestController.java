package com.example.eventy.controller;

import com.example.eventy.model.*;
import com.example.eventy.service.EventyService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class EventyRestController {
    private final EventyService s;

    public EventyRestController(EventyService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<Wydarzenie> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<ZapisNaWydarzenie> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<ZapisNaWydarzenie> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public ZapisNaWydarzenie dodaj(@RequestBody ZapisRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public ZapisNaWydarzenie anuluj(@PathVariable Long id) {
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
