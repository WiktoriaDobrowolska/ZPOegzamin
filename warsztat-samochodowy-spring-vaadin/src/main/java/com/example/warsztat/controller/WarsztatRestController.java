package com.example.warsztat.controller;

import com.example.warsztat.model.*;
import com.example.warsztat.service.WarsztatService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class WarsztatRestController {
    private final WarsztatService s;

    public WarsztatRestController(WarsztatService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<StanowiskoSerwisowe> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<ZlecenieNaprawy> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<ZlecenieNaprawy> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public ZlecenieNaprawy dodaj(@RequestBody ZlecenieNaprawyRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public ZlecenieNaprawy anuluj(@PathVariable Long id) {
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
