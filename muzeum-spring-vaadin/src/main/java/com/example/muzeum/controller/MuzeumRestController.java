package com.example.muzeum.controller;

import com.example.muzeum.model.*;
import com.example.muzeum.service.MuzeumService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class MuzeumRestController {
    private final MuzeumService s;

    public MuzeumRestController(MuzeumService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<Wystawa> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<RezerwacjaBiletu> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<RezerwacjaBiletu> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public RezerwacjaBiletu dodaj(@RequestBody RezerwacjaBiletuRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public RezerwacjaBiletu anuluj(@PathVariable Long id) {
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
