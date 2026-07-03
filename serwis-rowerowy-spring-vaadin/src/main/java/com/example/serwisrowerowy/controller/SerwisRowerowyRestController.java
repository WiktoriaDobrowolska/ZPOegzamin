package com.example.serwisrowerowy.controller;

import com.example.serwisrowerowy.model.*;
import com.example.serwisrowerowy.service.SerwisRowerowyService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SerwisRowerowyRestController {
    private final SerwisRowerowyService s;

    public SerwisRowerowyRestController(SerwisRowerowyService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<StanowiskoRowerowe> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<ZgloszenieSerwisowe> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<ZgloszenieSerwisowe> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public ZgloszenieSerwisowe dodaj(@RequestBody ZgloszenieSerwisoweRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public ZgloszenieSerwisowe anuluj(@PathVariable Long id) {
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
