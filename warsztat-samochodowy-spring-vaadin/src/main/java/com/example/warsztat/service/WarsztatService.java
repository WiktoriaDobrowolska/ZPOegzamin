package com.example.warsztat.service;

import com.example.warsztat.model.*;
import com.example.warsztat.repository.*;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class WarsztatService {
    private final StanowiskoSerwisoweRepository zasoby;
    private final ZlecenieNaprawyRepository rekordy;

    public WarsztatService(StanowiskoSerwisoweRepository z, ZlecenieNaprawyRepository r) {
        zasoby = z;
        rekordy = r;
    }

    public List<StanowiskoSerwisowe> wszystkieZasoby() {
        return zasoby.findAll().stream()
                .filter(StanowiskoSerwisowe::isAktywny)
                .sorted(Comparator.comparingDouble(StanowiskoSerwisowe::getCenaJednostkowa))
                .toList();
    }

    public boolean terminySieNakladaja(
            LocalDateTime od1, LocalDateTime do1, LocalDateTime od2, LocalDateTime do2) {
        return od1.isBefore(do2) && do1.isAfter(od2);
    }

    public List<StanowiskoSerwisowe> dostepne(LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        List<ZlecenieNaprawy> aktywne =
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
                                                                    r.getStanowiskoSerwisowe()
                                                                            .getId(),
                                                                    z.getId()))
                                            .mapToInt(ZlecenieNaprawy::getIlosc)
                                            .sum();
                            return zajete + ilosc <= z.getLiczbaDostepnych();
                        })
                .toList();
    }

    public double obliczKoszt(
            StanowiskoSerwisowe z, LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        double n = Math.max(1.0, Duration.between(od, doDaty).toMinutes() / 60.0);
        double rabat = n >= 7 ? 0.20 : n >= 4 ? 0.10 : 0;
        return Math.round(n * z.getCenaJednostkowa() * ilosc * (1 - rabat) * 100.0) / 100.0;
    }

    public ZlecenieNaprawy utworz(
            String u, Long id, LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        StanowiskoSerwisowe z =
                zasoby.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zasobu"));
        if (dostepne(od, doDaty, ilosc).stream().noneMatch(x -> Objects.equals(x.getId(), id)))
            throw new IllegalStateException("Wybrany zasób nie jest dostępny");
        ZlecenieNaprawy r = new ZlecenieNaprawy();
        r.setNazwaUzytkownika(u);
        r.setStanowiskoSerwisowe(z);
        r.setDataOd(od);
        r.setDataDo(doDaty);
        r.setIlosc(ilosc);
        r.setKoszt(obliczKoszt(z, od, doDaty, ilosc));
        r.setStatus("AKTYWNY");
        return rekordy.save(r);
    }

    public List<ZlecenieNaprawy> wszystkie() {
        return rekordy.findAll().stream()
                .sorted(Comparator.comparing(ZlecenieNaprawy::getDataOd))
                .toList();
    }

    public List<ZlecenieNaprawy> moje(String u) {
        return wszystkie().stream().filter(r -> u.equals(r.getNazwaUzytkownika())).toList();
    }

    public ZlecenieNaprawy anuluj(Long id) {
        ZlecenieNaprawy r = rekordy.findById(id).orElseThrow();
        r.setStatus("ANULOWANY");
        return rekordy.save(r);
    }

    public void usun(Long id) {
        rekordy.deleteById(id);
    }

    public double raport() {
        return rekordy.findAll().stream()
                .filter(r -> !"ANULOWANY".equals(r.getStatus()))
                .mapToDouble(ZlecenieNaprawy::getKoszt)
                .sum();
    }

    private void sprawdz(LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        if (od == null || doDaty == null || !od.isBefore(doDaty))
            throw new IllegalArgumentException("Data końcowa musi być późniejsza");
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
    }
}
