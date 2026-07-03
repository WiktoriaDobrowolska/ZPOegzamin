package com.example.akademik.controller;

import com.example.akademik.model.*;
import com.example.akademik.service.AkademikService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class AkademikRestController {
    private final AkademikService s;

    public AkademikRestController(AkademikService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<Pokoj> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<Zakwaterowanie> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<Zakwaterowanie> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public Zakwaterowanie dodaj(@RequestBody ZakwaterowanieRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public Zakwaterowanie anuluj(@PathVariable Long id) {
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
