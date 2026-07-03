package com.example.parking.service;

import com.example.parking.model.*;
import com.example.parking.repository.*;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class ParkingService {
    private final StrefaParkingowaRepository zasoby;
    private final RezerwacjaParkinguRepository rekordy;

    public ParkingService(StrefaParkingowaRepository z, RezerwacjaParkinguRepository r) {
        zasoby = z;
        rekordy = r;
    }

    public List<StrefaParkingowa> wszystkieZasoby() {
        return zasoby.findAll().stream()
                .filter(StrefaParkingowa::isAktywny)
                .sorted(Comparator.comparingDouble(StrefaParkingowa::getCenaJednostkowa))
                .toList();
    }

    public boolean terminySieNakladaja(LocalDate od1, LocalDate do1, LocalDate od2, LocalDate do2) {
        return od1.isBefore(do2) && do1.isAfter(od2);
    }

    public List<StrefaParkingowa> dostepne(LocalDate od, LocalDate doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        List<RezerwacjaParkingu> aktywne =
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
                                                                    r.getStrefaParkingowa().getId(),
                                                                    z.getId()))
                                            .mapToInt(RezerwacjaParkingu::getIlosc)
                                            .sum();
                            return zajete + ilosc <= z.getLiczbaDostepnych();
                        })
                .toList();
    }

    public double obliczKoszt(StrefaParkingowa z, LocalDate od, LocalDate doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        double n = ChronoUnit.DAYS.between(od, doDaty) + 1;
        double rabat = n >= 7 ? 0.20 : n >= 4 ? 0.10 : 0;
        return Math.round(n * z.getCenaJednostkowa() * ilosc * (1 - rabat) * 100.0) / 100.0;
    }

    public RezerwacjaParkingu utworz(String u, Long id, LocalDate od, LocalDate doDaty, int ilosc) {
        StrefaParkingowa z =
                zasoby.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zasobu"));
        if (dostepne(od, doDaty, ilosc).stream().noneMatch(x -> Objects.equals(x.getId(), id)))
            throw new IllegalStateException("Wybrany zasób nie jest dostępny");
        RezerwacjaParkingu r = new RezerwacjaParkingu();
        r.setNazwaUzytkownika(u);
        r.setStrefaParkingowa(z);
        r.setDataOd(od);
        r.setDataDo(doDaty);
        r.setIlosc(ilosc);
        r.setKoszt(obliczKoszt(z, od, doDaty, ilosc));
        r.setStatus("AKTYWNY");
        return rekordy.save(r);
    }

    public List<RezerwacjaParkingu> wszystkie() {
        return rekordy.findAll().stream()
                .sorted(Comparator.comparing(RezerwacjaParkingu::getDataOd))
                .toList();
    }

    public List<RezerwacjaParkingu> moje(String u) {
        return wszystkie().stream().filter(r -> u.equals(r.getNazwaUzytkownika())).toList();
    }

    public RezerwacjaParkingu anuluj(Long id) {
        RezerwacjaParkingu r = rekordy.findById(id).orElseThrow();
        r.setStatus("ANULOWANY");
        return rekordy.save(r);
    }

    public void usun(Long id) {
        rekordy.deleteById(id);
    }

    public double raport() {
        return rekordy.findAll().stream()
                .filter(r -> !"ANULOWANY".equals(r.getStatus()))
                .mapToDouble(RezerwacjaParkingu::getKoszt)
                .sum();
    }

    private void sprawdz(LocalDate od, LocalDate doDaty, int ilosc) {
        if (od == null || doDaty == null || !od.isBefore(doDaty))
            throw new IllegalArgumentException("Data końcowa musi być późniejsza");
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
    }
}
