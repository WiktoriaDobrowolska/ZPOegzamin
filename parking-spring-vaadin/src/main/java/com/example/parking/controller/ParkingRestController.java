package com.example.parking.controller;

import com.example.parking.model.*;
import com.example.parking.service.ParkingService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class ParkingRestController {
    private final ParkingService s;

    public ParkingRestController(ParkingService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<StrefaParkingowa> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<RezerwacjaParkingu> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<RezerwacjaParkingu> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public RezerwacjaParkingu dodaj(@RequestBody RezerwacjaParkinguRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public RezerwacjaParkingu anuluj(@PathVariable Long id) {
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
