package com.example.przychodnia.service;

import com.example.przychodnia.model.*;
import com.example.przychodnia.repository.*;

import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;

@Service
public class PrzychodniaService {
    private final PacjentRepository p;
    private final ZgloszeniePacjentaRepository z;

    public PrzychodniaService(PacjentRepository p, ZgloszeniePacjentaRepository z) {
        this.p = p;
        this.z = z;
    }

    public List<ZgloszeniePacjenta> wszystkie() {
        return z.findAll();
    }

    public List<ZgloszeniePacjenta> moje(String u) {
        return z.findAll().stream()
                .filter(x -> u.equals(x.getPacjent().getNazwaUzytkownika()))
                .toList();
    }

    public List<ZgloszeniePacjenta> kolejka(List<ZgloszeniePacjenta> l) {
        return l.stream()
                .filter(x -> "OCZEKUJE".equals(x.getStatus()))
                .sorted(
                        Comparator.comparing(ZgloszeniePacjenta::isPilne)
                                .reversed()
                                .thenComparing(
                                        x -> x.getPacjent().getWiek(), Comparator.reverseOrder())
                                .thenComparing(ZgloszeniePacjenta::getCzasZgloszenia))
                .toList();
    }

    public ZgloszeniePacjenta nastepny(List<ZgloszeniePacjenta> l) {
        return kolejka(l).stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Kolejka jest pusta"));
    }

    public ZgloszeniePacjenta zglos(String u, String imie, int wiek, String objawy, boolean pilne) {
        Pacjent pac =
                p.findAll().stream()
                        .filter(x -> u.equals(x.getNazwaUzytkownika()))
                        .findFirst()
                        .orElseGet(
                                () -> {
                                    Pacjent n = new Pacjent();
                                    n.setNazwaUzytkownika(u);
                                    n.setImie(imie);
                                    n.setWiek(wiek);
                                    return p.save(n);
                                });
        ZgloszeniePacjenta x = new ZgloszeniePacjenta();
        x.setPacjent(pac);
        x.setObjawy(objawy);
        x.setPilne(pilne);
        x.setCzasZgloszenia(LocalDateTime.now());
        x.setStatus("OCZEKUJE");
        return z.save(x);
    }

    public ZgloszeniePacjenta wezNastepnego() {
        ZgloszeniePacjenta x = nastepny(z.findAll());
        x.setStatus("W_TRAKCIE");
        return z.save(x);
    }

    public ZgloszeniePacjenta anuluj(Long id) {
        ZgloszeniePacjenta x = z.findById(id).orElseThrow();
        x.setStatus("ANULOWANY");
        return z.save(x);
    }

    public void usun(Long id) {
        z.deleteById(id);
    }

    public Map<Boolean, Long> raport() {
        return z.findAll().stream()
                .filter(x -> !"ANULOWANY".equals(x.getStatus()))
                .collect(
                        java.util.stream.Collectors.groupingBy(
                                ZgloszeniePacjenta::isPilne,
                                java.util.stream.Collectors.counting()));
    }
}
