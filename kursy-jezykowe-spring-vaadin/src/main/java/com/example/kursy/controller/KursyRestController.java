package com.example.kursy.controller;

import com.example.kursy.model.*;
import com.example.kursy.service.KursyService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class KursyRestController {
    private final KursyService s;

    public KursyRestController(KursyService s) {
        this.s = s;
    }

    @GetMapping("/zasoby")
    public List<KursJezykowy> zasoby() {
        return s.wszystkieZasoby();
    }

    @GetMapping("/rekordy")
    public List<ZapisNaKurs> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rekordy/moje")
    public List<ZapisNaKurs> moje() {
        return s.moje(u());
    }

    @PostMapping("/rekordy")
    public ZapisNaKurs dodaj(@RequestBody ZapisNaKursRequest r) {
        return s.utworz(u(), r.zasobId(), r.dataOd(), r.dataDo(), r.ilosc());
    }

    @PutMapping("/rekordy/{id}/anuluj")
    public ZapisNaKurs anuluj(@PathVariable Long id) {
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
