package com.example.szkola.service;

import com.example.szkola.model.*;
import com.example.szkola.repository.*;

import org.springframework.stereotype.*;

import java.time.*;
import java.util.*;
import java.util.stream.*;

@Service
public class SzkolaService {
    private final UczenRepository uczniowie;
    private final PrzedmiotRepository przedmioty;
    private final OcenaRepository oceny;

    public SzkolaService(UczenRepository u, PrzedmiotRepository p, OcenaRepository o) {
        uczniowie = u;
        przedmioty = p;
        oceny = o;
    }

    public Ocena dodaj(Long uczenId, Long przedmiotId, double wartosc, int waga, String opis) {
        if (wartosc < 1 || wartosc > 6 || waga < 1)
            throw new IllegalArgumentException("Ocena 1-6 i dodatnia waga");
        Ocena o = new Ocena();
        o.setUczen(uczniowie.findById(uczenId).orElseThrow());
        o.setPrzedmiot(przedmioty.findById(przedmiotId).orElseThrow());
        o.setWartosc(wartosc);
        o.setWaga(waga);
        o.setOpis(opis);
        o.setData(LocalDate.now());
        return oceny.save(o);
    }

    public double sredniaWazona(List<Ocena> lista) {
        int sumaWag = lista.stream().mapToInt(Ocena::getWaga).sum();
        if (sumaWag == 0) throw new IllegalArgumentException("Brak ocen");
        return Math.round(
                        lista.stream().mapToDouble(o -> o.getWartosc() * o.getWaga()).sum()
                                / sumaWag
                                * 100.0)
                / 100.0;
    }

    public List<Ocena> moje(String u) {
        return oceny.findAll().stream()
                .filter(o -> u.equals(o.getUczen().getNazwaUzytkownika()))
                .sorted(Comparator.comparing(Ocena::getData).reversed())
                .toList();
    }

    public List<Ocena> wszystkie() {
        return oceny.findAll();
    }

    public List<Uczen> uczniowie() {
        return uczniowie.findAll();
    }

    public List<Przedmiot> przedmioty() {
        return przedmioty.findAll();
    }

    public Map<String, Double> raportSrednich() {
        return oceny.findAll().stream()
                .collect(
                        Collectors.groupingBy(
                                o -> o.getPrzedmiot().getNazwa(),
                                Collectors.averagingDouble(Ocena::getWartosc)));
    }

    public void usun(Long id) {
        oceny.deleteById(id);
    }
}
