package com.example.bank.service;

import com.example.bank.model.*;
import com.example.bank.repository.*;

import org.springframework.stereotype.*;

import java.time.*;
import java.util.*;
import java.util.stream.*;

@Service
public class BankService {
    private final KontoRepository konta;
    private final TransakcjaRepository transakcje;

    public BankService(KontoRepository k, TransakcjaRepository t) {
        konta = k;
        transakcje = t;
    }

    public double oplata(String typ, double kwota) {
        if (kwota <= 0) throw new IllegalArgumentException("Kwota musi być dodatnia");
        return "WYPLATA".equals(typ) && kwota > 1000 ? Math.round(kwota * 0.01 * 100.0) / 100.0 : 0;
    }

    public Transakcja wykonaj(Long id, String typ, double kwota) {
        Konto k = konta.findById(id).orElseThrow();
        double o = oplata(typ, kwota);
        if ("WYPLATA".equals(typ) && k.getSaldo() < kwota + o)
            throw new IllegalStateException("Brak środków");
        k.setSaldo("WPLATA".equals(typ) ? k.getSaldo() + kwota : k.getSaldo() - kwota - o);
        konta.save(k);
        Transakcja t = new Transakcja();
        t.setKonto(k);
        t.setTyp(typ);
        t.setKwota(kwota);
        t.setOplata(o);
        t.setData(LocalDateTime.now());
        t.setStatus("ZAKSIEGOWANA");
        return transakcje.save(t);
    }

    public List<Konto> mojeKonta(String u) {
        return konta.findAll().stream()
                .filter(Konto::isAktywne)
                .filter(k -> u.equals(k.getNazwaUzytkownika()))
                .sorted(Comparator.comparing(Konto::getNumer))
                .toList();
    }

    public List<Transakcja> wszystkie() {
        return transakcje.findAll();
    }

    public List<Transakcja> moje(String u) {
        return wszystkie().stream()
                .filter(t -> u.equals(t.getKonto().getNazwaUzytkownika()))
                .toList();
    }

    public Transakcja anuluj(Long id) {
        Transakcja t = transakcje.findById(id).orElseThrow();
        t.setStatus("ANULOWANA");
        return transakcje.save(t);
    }

    public void usun(Long id) {
        transakcje.deleteById(id);
    }

    public Map<String, Double> raport() {
        return transakcje.findAll().stream()
                .filter(t -> !"ANULOWANA".equals(t.getStatus()))
                .collect(
                        Collectors.groupingBy(
                                Transakcja::getTyp,
                                Collectors.summingDouble(Transakcja::getKwota)));
    }
}
