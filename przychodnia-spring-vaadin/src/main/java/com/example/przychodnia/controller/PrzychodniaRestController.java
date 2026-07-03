package com.example.przychodnia.controller;

import com.example.przychodnia.model.*;
import com.example.przychodnia.service.PrzychodniaService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class PrzychodniaRestController {
    private final PrzychodniaService s;

    public PrzychodniaRestController(PrzychodniaService s) {
        this.s = s;
    }

    @GetMapping("/zgloszenia")
    List<ZgloszeniePacjenta> w() {
        return s.wszystkie();
    }

    @GetMapping("/zgloszenia/moje")
    List<ZgloszeniePacjenta> m() {
        return s.moje(u());
    }

    @PostMapping("/zgloszenia")
    ZgloszeniePacjenta d(@RequestBody ZgloszenieRequest r) {
        return s.zglos(u(), r.imie(), r.wiek(), r.objawy(), r.pilne());
    }

    @PutMapping("/zgloszenia/nastepny")
    ZgloszeniePacjenta n() {
        return s.wezNastepnego();
    }

    @PutMapping("/zgloszenia/{id}/anuluj")
    ZgloszeniePacjenta a(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/zgloszenia/{id}")
    void x(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport")
    Map<Boolean, Long> r() {
        return s.raport();
    }

    private String u() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
