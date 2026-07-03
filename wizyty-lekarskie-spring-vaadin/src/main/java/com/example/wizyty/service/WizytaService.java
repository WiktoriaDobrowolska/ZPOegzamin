package com.example.wizyty.service;

import com.example.wizyty.model.*;
import com.example.wizyty.repository.*;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class WizytaService {
    private final LekarzRepository zasoby;
    private final WizytaRepository rekordy;

    public WizytaService(LekarzRepository z, WizytaRepository r) {
        zasoby = z;
        rekordy = r;
    }

    public List<Lekarz> wszystkieZasoby() {
        return zasoby.findAll().stream()
                .filter(Lekarz::isAktywny)
                .sorted(Comparator.comparingDouble(Lekarz::getCenaJednostkowa))
                .toList();
    }

    public boolean terminySieNakladaja(
            LocalDateTime od1, LocalDateTime do1, LocalDateTime od2, LocalDateTime do2) {
        return od1.isBefore(do2) && do1.isAfter(od2);
    }

    public List<Lekarz> dostepne(LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        List<Wizyta> aktywne =
                rekordy.findAll().stream()
                        .filter(r -> !"ANULOWANY".equals(r.getStatus()))
                        .filter(r -> terminySieNakladaja(od, doDaty, r.getDataOd(), r.getDataDo()))
                        .toList();
        return wszystkieZasoby().stream()
                .filter(z -> z.getLiczbaDostepnych() >= ilosc)
                .filter(
                        z -> {
                            int zajete =
                                    aktywne.stream()
                                            .filter(
                                                    r ->
                                                            Objects.equals(
                                                                    r.getLekarz().getId(),
                                                                    z.getId()))
                                            .mapToInt(Wizyta::getIlosc)
                                            .sum();
                            return zajete + ilosc <= z.getLiczbaDostepnych();
                        })
                .toList();
    }

    public double obliczKoszt(Lekarz z, LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        double n = Math.max(1.0, Duration.between(od, doDaty).toMinutes() / 60.0);
        double rabat = n >= 7 ? 0.20 : n >= 4 ? 0.10 : 0;
        return Math.round(n * z.getCenaJednostkowa() * ilosc * (1 - rabat) * 100.0) / 100.0;
    }

    public Wizyta utworz(String u, Long id, LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        Lekarz z =
                zasoby.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zasobu"));
        if (dostepne(od, doDaty, ilosc).stream().noneMatch(x -> Objects.equals(x.getId(), id)))
            throw new IllegalStateException("Wybrany zasób nie jest dostępny");
        Wizyta r = new Wizyta();
        r.setNazwaUzytkownika(u);
        r.setLekarz(z);
        r.setDataOd(od);
        r.setDataDo(doDaty);
        r.setIlosc(ilosc);
        r.setKoszt(obliczKoszt(z, od, doDaty, ilosc));
        r.setStatus("AKTYWNY");
        return rekordy.save(r);
    }

    public List<Wizyta> wszystkie() {
        return rekordy.findAll().stream().sorted(Comparator.comparing(Wizyta::getDataOd)).toList();
    }

    public List<Wizyta> moje(String u) {
        return wszystkie().stream().filter(r -> u.equals(r.getNazwaUzytkownika())).toList();
    }

    public Wizyta anuluj(Long id) {
        Wizyta r = rekordy.findById(id).orElseThrow();
        r.setStatus("ANULOWANY");
        return rekordy.save(r);
    }

    public void usun(Long id) {
        rekordy.deleteById(id);
    }

    public double raport() {
        return rekordy.findAll().stream()
                .filter(r -> !"ANULOWANY".equals(r.getStatus()))
                .mapToDouble(Wizyta::getKoszt)
                .sum();
    }

    private void sprawdz(LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        if (od == null || doDaty == null || !od.isBefore(doDaty))
            throw new IllegalArgumentException("Data końcowa musi być późniejsza");
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
    }
}
