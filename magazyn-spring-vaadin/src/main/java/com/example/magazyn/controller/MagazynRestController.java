package com.example.magazyn.controller;

import com.example.magazyn.model.*;
import com.example.magazyn.service.MagazynService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class MagazynRestController {
    private final MagazynService s;

    public MagazynRestController(MagazynService s) {
        this.s = s;
    }

    @GetMapping("/produkty")
    public List<Produkt> produkty() {
        return s.dostepne();
    }

    @GetMapping("/operacje")
    public List<RuchMagazynowy> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/operacje/moje")
    public List<RuchMagazynowy> moje() {
        return s.moje(u());
    }

    @PostMapping("/operacje")
    public RuchMagazynowy dodaj(@RequestBody RuchMagazynowyRequest r) {
        return s.wykonaj(u(), r.produktId(), r.typ(), r.ilosc());
    }

    @PutMapping("/operacje/{id}/anuluj")
    public RuchMagazynowy anuluj(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/operacje/{id}")
    public void usun(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport")
    public Map<String, Double> raport() {
        return s.raport();
    }

    private String u() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
