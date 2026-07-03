package com.example.schronisko.service;

import com.example.schronisko.model.*;
import com.example.schronisko.repository.*;

import org.springframework.stereotype.*;

import java.time.*;
import java.util.*;

@Service
public class SchroniskoService {
    private final ZwierzeRepository zwierzeta;
    private final AdopcjaRepository adopcje;

    public SchroniskoService(ZwierzeRepository z, AdopcjaRepository a) {
        zwierzeta = z;
        adopcje = a;
    }

    public int wynik(Zwierze z, String rozmiar, int maksWiek) {
        int punkty = 0;
        if (z.getRozmiar().equalsIgnoreCase(rozmiar)) punkty += 60;
        if (z.getWiek() <= maksWiek) punkty += 40;
        return punkty;
    }

    public List<Zwierze> polecane(String rozmiar, int maksWiek) {
        return zwierzeta.findAll().stream()
                .filter(z -> !z.isAdoptowane())
                .sorted(
                        Comparator.comparingInt((Zwierze z) -> wynik(z, rozmiar, maksWiek))
                                .reversed()
                                .thenComparingInt(Zwierze::getWiek))
                .toList();
    }

    public Adopcja adoptuj(String u, Long id, String rozmiar, int maksWiek) {
        Zwierze z = zwierzeta.findById(id).orElseThrow();
        if (z.isAdoptowane()) throw new IllegalStateException("Zwierzę jest już adoptowane");
        z.setAdoptowane(true);
        zwierzeta.save(z);
        Adopcja a = new Adopcja();
        a.setNazwaUzytkownika(u);
        a.setZwierze(z);
        a.setPreferowanyRozmiar(rozmiar);
        a.setMaksymalnyWiek(maksWiek);
        a.setWynikDopasowania(wynik(z, rozmiar, maksWiek));
        a.setData(LocalDate.now());
        a.setStatus("ZAAKCEPTOWANA");
        return adopcje.save(a);
    }

    public List<Adopcja> wszystkie() {
        return adopcje.findAll();
    }

    public List<Adopcja> moje(String u) {
        return wszystkie().stream().filter(a -> u.equals(a.getNazwaUzytkownika())).toList();
    }

    public Adopcja anuluj(Long id) {
        Adopcja a = adopcje.findById(id).orElseThrow();
        a.setStatus("ANULOWANA");
        a.getZwierze().setAdoptowane(false);
        zwierzeta.save(a.getZwierze());
        return adopcje.save(a);
    }

    public void usun(Long id) {
        adopcje.deleteById(id);
    }

    public Map<String, Long> raport() {
        return zwierzeta.findAll().stream()
                .collect(
                        java.util.stream.Collectors.groupingBy(
                                Zwierze::getGatunek, java.util.stream.Collectors.counting()));
    }
}
