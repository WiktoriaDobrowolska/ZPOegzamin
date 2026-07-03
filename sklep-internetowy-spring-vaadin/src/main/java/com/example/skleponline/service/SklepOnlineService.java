package com.example.skleponline.service;

import com.example.skleponline.model.*;
import com.example.skleponline.repository.*;

import org.springframework.stereotype.*;

import java.time.*;
import java.util.*;
import java.util.stream.*;

@Service
public class SklepOnlineService {
    private final ProduktRepository produkty;
    private final ZamowienieRepository operacje;

    public SklepOnlineService(ProduktRepository p, ZamowienieRepository o) {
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
        double rabat = ilosc >= 10 ? 0.10 : ilosc >= 5 ? 0.05 : 0;
        return Math.round(p.getCena() * ilosc * (1 - rabat) * 100.0) / 100.0;
    }

    public Zamowienie wykonaj(String u, Long id, String typ, int ilosc) {
        Produkt p = produkty.findById(id).orElseThrow();
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
        boolean przyjecie = false;
        if (!przyjecie && p.getStan() < ilosc)
            throw new IllegalStateException("Za mały stan produktu");
        p.setStan(przyjecie ? p.getStan() + ilosc : p.getStan() - ilosc);
        produkty.save(p);
        Zamowienie o = new Zamowienie();
        o.setNazwaUzytkownika(u);
        o.setProdukt(p);
        o.setTyp(typ);
        o.setIlosc(ilosc);
        o.setWartosc(obliczWartosc(p, ilosc));
        o.setData(LocalDateTime.now());
        o.setStatus("ZREALIZOWANY");
        return operacje.save(o);
    }

    public List<Zamowienie> wszystkie() {
        return operacje.findAll().stream()
                .sorted(Comparator.comparing(Zamowienie::getData).reversed())
                .toList();
    }

    public List<Zamowienie> moje(String u) {
        return wszystkie().stream().filter(o -> u.equals(o.getNazwaUzytkownika())).toList();
    }

    public Zamowienie anuluj(Long id) {
        Zamowienie o = operacje.findById(id).orElseThrow();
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
                                Zamowienie::getTyp,
                                Collectors.summingDouble(Zamowienie::getWartosc)));
    }
}
