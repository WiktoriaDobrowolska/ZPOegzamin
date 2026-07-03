package com.example.schronisko.controller;

import com.example.schronisko.model.*;
import com.example.schronisko.service.*;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SchroniskoRestController {
    private final SchroniskoService s;

    public SchroniskoRestController(SchroniskoService s) {
        this.s = s;
    }

    @GetMapping("/zwierzeta")
    public List<Zwierze> polecane(@RequestParam String rozmiar, @RequestParam int maksWiek) {
        return s.polecane(rozmiar, maksWiek);
    }

    @GetMapping("/adopcje")
    public List<Adopcja> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/adopcje/moje")
    public List<Adopcja> moje() {
        return s.moje(u());
    }

    @PostMapping("/adopcje")
    public Adopcja dodaj(@RequestBody AdopcjaRequest r) {
        return s.adoptuj(u(), r.zwierzeId(), r.preferowanyRozmiar(), r.maksymalnyWiek());
    }

    @PutMapping("/adopcje/{id}/anuluj")
    public Adopcja anuluj(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/adopcje/{id}")
    public void usun(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport")
    public Map<String, Long> raport() {
        return s.raport();
    }

    private String u() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
