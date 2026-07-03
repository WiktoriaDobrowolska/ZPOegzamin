package com.example.silownia.service;

import com.example.silownia.model.*;
import com.example.silownia.repository.*;

import org.springframework.stereotype.*;

import java.time.*;
import java.util.*;

@Service
public class SilowniaService {
    private final KlientSilowniRepository klienci;
    private final KarnetRepository karnety;
    private final WejscieRepository wejscia;

    public SilowniaService(KlientSilowniRepository k, KarnetRepository r, WejscieRepository w) {
        klienci = k;
        karnety = r;
        wejscia = w;
    }

    public double obliczCene(int dni, int limit) {
        if (dni < 1 || limit < 1)
            throw new IllegalArgumentException("Dni i limit muszą być dodatnie");
        double baza = dni * 3 + limit * 5;
        double rabat = limit >= 20 ? 0.15 : limit >= 10 ? 0.08 : 0;
        return Math.round(baza * (1 - rabat) * 100.0) / 100.0;
    }

    public Karnet kup(String u, int dni, int limit) {
        KlientSilowni k =
                klienci.findAll().stream()
                        .filter(x -> u.equals(x.getNazwaUzytkownika()))
                        .findFirst()
                        .orElseThrow();
        Karnet x = new Karnet();
        x.setKlient(k);
        x.setTyp(limit >= 20 ? "OPEN" : "LIMITOWANY");
        x.setDataOd(LocalDate.now());
        x.setDataDo(LocalDate.now().plusDays(dni));
        x.setLimitWejsc(limit);
        x.setCena(obliczCene(dni, limit));
        x.setStatus("AKTYWNY");
        return karnety.save(x);
    }

    public boolean moznaWejsc(Karnet k, LocalDate d) {
        return "AKTYWNY".equals(k.getStatus())
                && !d.isBefore(k.getDataOd())
                && !d.isAfter(k.getDataDo())
                && k.getWykorzystaneWejscia() < k.getLimitWejsc();
    }

    public Wejscie wejdz(Long id) {
        Karnet k = karnety.findById(id).orElseThrow();
        if (!moznaWejsc(k, LocalDate.now()))
            throw new IllegalStateException("Karnet nie pozwala na wejście");
        k.setWykorzystaneWejscia(k.getWykorzystaneWejscia() + 1);
        karnety.save(k);
        Wejscie w = new Wejscie();
        w.setKarnet(k);
        w.setCzas(LocalDateTime.now());
        return wejscia.save(w);
    }

    public List<Karnet> wszystkie() {
        return karnety.findAll();
    }

    public List<Karnet> moje(String u) {
        return wszystkie().stream()
                .filter(k -> u.equals(k.getKlient().getNazwaUzytkownika()))
                .toList();
    }

    public Karnet anuluj(Long id) {
        Karnet k = karnety.findById(id).orElseThrow();
        k.setStatus("ANULOWANY");
        return karnety.save(k);
    }

    public void usun(Long id) {
        karnety.deleteById(id);
    }

    public long raport() {
        return karnety.findAll().stream().filter(k -> moznaWejsc(k, LocalDate.now())).count();
    }
}
