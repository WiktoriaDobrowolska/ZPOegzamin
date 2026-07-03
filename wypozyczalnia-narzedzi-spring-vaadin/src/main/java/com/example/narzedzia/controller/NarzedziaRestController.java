package com.example.narzedzia.controller;

import com.example.narzedzia.model.*;
import com.example.narzedzia.service.NarzedziaService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class NarzedziaRestController {
    private final NarzedziaService s;

    public NarzedziaRestController(NarzedziaService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<Narzedzie> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<WypozyczenieNarzedzia> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<WypozyczenieNarzedzia> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public WypozyczenieNarzedzia dodaj(@RequestBody WypozyczenieNarzedziaRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public WypozyczenieNarzedzia anuluj(@PathVariable Long id) {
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
