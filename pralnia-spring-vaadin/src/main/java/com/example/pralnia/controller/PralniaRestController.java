package com.example.pralnia.controller;

import com.example.pralnia.model.*;
import com.example.pralnia.service.PralniaService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class PralniaRestController {
    private final PralniaService s;

    public PralniaRestController(PralniaService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<UslugaPralnicza> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<ZleceniePrania> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<ZleceniePrania> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public ZleceniePrania dodaj(@RequestBody ZleceniePraniaRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public ZleceniePrania anuluj(@PathVariable Long id) {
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
