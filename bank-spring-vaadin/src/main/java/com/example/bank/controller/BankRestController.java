package com.example.bank.controller;

import com.example.bank.model.*;
import com.example.bank.service.*;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class BankRestController {
    private final BankService s;

    public BankRestController(BankService s) {
        this.s = s;
    }

    @GetMapping("/konta/moje")
    public List<Konto> konta() {
        return s.mojeKonta(u());
    }

    @GetMapping("/transakcje")
    public List<Transakcja> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/transakcje/moje")
    public List<Transakcja> moje() {
        return s.moje(u());
    }

    @PostMapping("/transakcje")
    public Transakcja dodaj(@RequestBody TransakcjaRequest r) {
        return s.wykonaj(r.kontoId(), r.typ(), r.kwota());
    }

    @PutMapping("/transakcje/{id}/anuluj")
    public Transakcja anuluj(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/transakcje/{id}")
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
