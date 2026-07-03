package com.example.restauracja.controller;

import com.example.restauracja.model.*;
import com.example.restauracja.service.RestauracjaService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class RestauracjaRestController {
    private final RestauracjaService s;

    public RestauracjaRestController(RestauracjaService s) {
        this.s = s;
    }

    @GetMapping("/stoliki")
    List<Stolik> stoliki() {
        return s.stoliki();
    }

    @GetMapping("/rezerwacje")
    List<RezerwacjaStolika> wszystkie() {
        return s.wszystkie();
    }

    @GetMapping("/rezerwacje/moje")
    List<RezerwacjaStolika> moje() {
        return s.moje(user());
    }

    @PostMapping("/rezerwacje")
    RezerwacjaStolika dodaj(@RequestBody RezerwacjaRequest r) {
        return s.zarezerwuj(user(), r.dataOd(), r.dataDo(), r.liczbaOsob());
    }

    @PutMapping("/rezerwacje/{id}/anuluj")
    RezerwacjaStolika anuluj(@PathVariable Long id) {
        return s.anuluj(id);
    }

    @DeleteMapping("/rezerwacje/{id}")
    void usun(@PathVariable Long id) {
        s.usun(id);
    }

    @GetMapping("/raport/oblozenie")
    Map<String, Long> raport() {
        return s.raport();
    }

    private String user() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
