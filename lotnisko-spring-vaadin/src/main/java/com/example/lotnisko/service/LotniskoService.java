package com.example.lotnisko.service;

import com.example.lotnisko.model.*;
import com.example.lotnisko.repository.*;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LotniskoService {
    private final OdprawaRepository o;

    public LotniskoService(OdprawaRepository o) {
        this.o = o;
    }

    public double limit(TypBiletu t) {
        return switch (t) {
            case ECONOMY -> 20;
            case BUSINESS -> 30;
            case FIRST -> 40;
        };
    }

    public double oplata(Bilet b, List<Bagaz> l, boolean p) {
        double w = l.stream().mapToDouble(Bagaz::getWaga).sum();
        return Math.max(0, w - limit(b.getTyp())) * 20 + (p ? 50 : 0);
    }

    public List<Odprawa> wszystkie() {
        return o.findAll();
    }

    public List<Odprawa> moje(String u) {
        return o.findAll().stream()
                .filter(x -> u.equals(x.getBilet().getNazwaUzytkownika()))
                .toList();
    }

    public Odprawa zapisz(Odprawa x) {
        x.setOplata(oplata(x.getBilet(), x.getBagaze(), x.isPriorytet()));
        x.setStatus("ODPRAWIONY");
        x.getBagaze().stream().forEach(b -> b.setOdprawa(x));
        return o.save(x);
    }

    public Odprawa anuluj(Long id) {
        Odprawa x = o.findById(id).orElseThrow();
        x.setStatus("ANULOWANY");
        return o.save(x);
    }

    public void usun(Long id) {
        o.deleteById(id);
    }

    public double raport() {
        return o.findAll().stream()
                .filter(x -> !"ANULOWANY".equals(x.getStatus()))
                .mapToDouble(Odprawa::getOplata)
                .sum();
    }
}
