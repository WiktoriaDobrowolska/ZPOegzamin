package com.example.szkola.controller;

import com.example.szkola.model.*;
import com.example.szkola.service.*;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SzkolaRestController {
    private final SzkolaService s;

    public SzkolaRestController(SzkolaService s) {
        this.s = s;
    }

    @GetMapping("/oceny")
    public List<Ocena> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/oceny/moje")
    public List<Ocena> moje() {
        return s.moje(SecurityContextHolder.getContext().getAuthentication().getName());
    }

    @PostMapping("/oceny")
    public Ocena dodaj(@RequestBody OcenaRequest r) {
        return s.dodaj(r.uczenId(), r.przedmiotId(), r.wartosc(), r.waga(), r.opis());
    }

    @DeleteMapping("/oceny/{id}")
    public void usun(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport")
    public Map<String, Double> raport() {
        return s.raportSrednich();
    }
}
