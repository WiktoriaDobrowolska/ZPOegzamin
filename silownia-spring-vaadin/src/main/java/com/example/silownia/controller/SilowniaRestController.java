package com.example.silownia.controller;

import com.example.silownia.model.*;
import com.example.silownia.service.*;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SilowniaRestController {
    private final SilowniaService s;

    public SilowniaRestController(SilowniaService s) {
        this.s = s;
    }

    @GetMapping("/karnety")
    public List<Karnet> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/karnety/moje")
    public List<Karnet> moje() {
        return s.moje(u());
    }

    @PostMapping("/karnety")
    public Karnet kup(@RequestBody KarnetRequest r) {
        return s.kup(u(), r.dni(), r.limitWejsc());
    }

    @PostMapping("/karnety/{id}/wejscie")
    public Wejscie wejdz(@PathVariable Long id) {
        return s.wejdz(id);
    }

    @PutMapping("/karnety/{id}/anuluj")
    public Karnet anuluj(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/karnety/{id}")
    public void usun(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport")
    public Map<String, Long> raport() {
        return Map.of("aktywneKarnety", s.raport());
    }

    private String u() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
