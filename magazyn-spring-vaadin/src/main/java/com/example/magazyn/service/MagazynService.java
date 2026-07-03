package com.example.magazyn.service;

import com.example.magazyn.model.*;
import com.example.magazyn.repository.*;

import org.springframework.stereotype.*;

import java.time.*;
import java.util.*;
import java.util.stream.*;

@Service
public class MagazynService {
    private final ProduktRepository produkty;
    private final RuchMagazynowyRepository operacje;

    public MagazynService(ProduktRepository p, RuchMagazynowyRepository o) {
        produkty = p;
        operacje = o;
    }

    public List<Produkt> dostepne() {
        return produkty.findAll().stream()
                .filter(Produkt::isAktywny)
                .filter(p -> p.getStan() > 0)
                .sorted(Comparator.comparingDouble(Produkt::getCena))
                .toList();
    }

    public double obliczWartosc(Produkt p, int ilosc) {
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
        return Math.round(p.getCena() * ilosc * 100.0) / 100.0;
    }

    public RuchMagazynowy wykonaj(String u, Long id, String typ, int ilosc) {
        Produkt p = produkty.findById(id).orElseThrow();
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
        boolean przyjecie = "PRZYJECIE".equalsIgnoreCase(typ);
        if (!przyjecie && p.getStan() < ilosc)
            throw new IllegalStateException("Za mały stan produktu");
        p.setStan(przyjecie ? p.getStan() + ilosc : p.getStan() - ilosc);
        produkty.save(p);
        RuchMagazynowy o = new RuchMagazynowy();
        o.setNazwaUzytkownika(u);
        o.setProdukt(p);
        o.setTyp(typ);
        o.setIlosc(ilosc);
        o.setWartosc(obliczWartosc(p, ilosc));
        o.setData(LocalDateTime.now());
        o.setStatus("ZREALIZOWANY");
        return operacje.save(o);
    }

    public List<RuchMagazynowy> wszystkie() {
        return operacje.findAll().stream()
                .sorted(Comparator.comparing(RuchMagazynowy::getData).reversed())
                .toList();
    }

    public List<RuchMagazynowy> moje(String u) {
        return wszystkie().stream().filter(o -> u.equals(o.getNazwaUzytkownika())).toList();
    }

    public RuchMagazynowy anuluj(Long id) {
        RuchMagazynowy o = operacje.findById(id).orElseThrow();
        o.setStatus("ANULOWANY");
        return operacje.save(o);
    }

    public void usun(Long id) {
        operacje.deleteById(id);
    }

    public Map<String, Double> raport() {
        return operacje.findAll().stream()
                .filter(o -> !"ANULOWANY".equals(o.getStatus()))
                .collect(
                        Collectors.groupingBy(
                                RuchMagazynowy::getTyp,
                                Collectors.summingDouble(RuchMagazynowy::getWartosc)));
    }
}
