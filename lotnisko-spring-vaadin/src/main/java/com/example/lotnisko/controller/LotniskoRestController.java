package com.example.lotnisko.controller;

import com.example.lotnisko.model.*;
import com.example.lotnisko.service.LotniskoService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class LotniskoRestController {
    private final LotniskoService s;

    public LotniskoRestController(LotniskoService s) {
        this.s = s;
    }

    @GetMapping("/odprawy")
    List<Odprawa> w() {
        return s.wszystkie();
    }

    @GetMapping("/odprawy/moje")
    List<Odprawa> m() {
        return s.moje(u());
    }

    @PostMapping("/odprawy")
    Odprawa d(@RequestBody OdprawaRequest r) {
        Bilet b = new Bilet();
        b.setNazwaUzytkownika(u());
        b.setImiePasazera(r.imie());
        b.setNumer(r.numer());
        b.setTyp(r.typ());
        Odprawa o = new Odprawa();
        o.setBilet(b);
        o.setPriorytet(r.priorytet());
        o.setBagaze(
                r.wagi().stream()
                        .map(
                                x -> {
                                    Bagaz g = new Bagaz();
                                    g.setWaga(x);
                                    return g;
                                })
                        .toList());
        return s.zapisz(o);
    }

    @PutMapping("/odprawy/{id}/anuluj")
    Odprawa a(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/odprawy/{id}")
    void x(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport/oplaty")
    double r() {
        return s.raport();
    }

    private String u() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
