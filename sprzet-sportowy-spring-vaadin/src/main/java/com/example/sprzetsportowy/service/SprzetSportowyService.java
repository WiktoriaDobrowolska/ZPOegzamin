package com.example.sprzetsportowy.service;

import com.example.sprzetsportowy.model.*;
import com.example.sprzetsportowy.repository.*;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class SprzetSportowyService {
    private final SprzetSportowyRepository zasoby;
    private final WypozyczenieSprzetuRepository rekordy;

    public SprzetSportowyService(SprzetSportowyRepository z, WypozyczenieSprzetuRepository r) {
        zasoby = z;
        rekordy = r;
    }

    public List<SprzetSportowy> wszystkieZasoby() {
        return zasoby.findAll().stream()
                .filter(SprzetSportowy::isAktywny)
                .sorted(Comparator.comparingDouble(SprzetSportowy::getCenaJednostkowa))
                .toList();
    }

    public boolean terminySieNakladaja(LocalDate od1, LocalDate do1, LocalDate od2, LocalDate do2) {
        return od1.isBefore(do2) && do1.isAfter(od2);
    }

    public List<SprzetSportowy> dostepne(LocalDate od, LocalDate doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        List<WypozyczenieSprzetu> aktywne =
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
                                                                    r.getSprzetSportowy().getId(),
                                                                    z.getId()))
                                            .mapToInt(WypozyczenieSprzetu::getIlosc)
                                            .sum();
                            return zajete + ilosc <= z.getLiczbaDostepnych();
                        })
                .toList();
    }

    public double obliczKoszt(SprzetSportowy z, LocalDate od, LocalDate doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        double n = ChronoUnit.DAYS.between(od, doDaty) + 1;
        double rabat = n >= 7 ? 0.20 : n >= 4 ? 0.10 : 0;
        return Math.round(n * z.getCenaJednostkowa() * ilosc * (1 - rabat) * 100.0) / 100.0;
    }

    public WypozyczenieSprzetu utworz(
            String u, Long id, LocalDate od, LocalDate doDaty, int ilosc) {
        SprzetSportowy z =
                zasoby.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zasobu"));
        if (dostepne(od, doDaty, ilosc).stream().noneMatch(x -> Objects.equals(x.getId(), id)))
            throw new IllegalStateException("Wybrany zasób nie jest dostępny");
        WypozyczenieSprzetu r = new WypozyczenieSprzetu();
        r.setNazwaUzytkownika(u);
        r.setSprzetSportowy(z);
        r.setDataOd(od);
        r.setDataDo(doDaty);
        r.setIlosc(ilosc);
        r.setKoszt(obliczKoszt(z, od, doDaty, ilosc));
        r.setStatus("AKTYWNY");
        return rekordy.save(r);
    }

    public List<WypozyczenieSprzetu> wszystkie() {
        return rekordy.findAll().stream()
                .sorted(Comparator.comparing(WypozyczenieSprzetu::getDataOd))
                .toList();
    }

    public List<WypozyczenieSprzetu> moje(String u) {
        return wszystkie().stream().filter(r -> u.equals(r.getNazwaUzytkownika())).toList();
    }

    public WypozyczenieSprzetu anuluj(Long id) {
        WypozyczenieSprzetu r = rekordy.findById(id).orElseThrow();
        r.setStatus("ANULOWANY");
        return rekordy.save(r);
    }

    public void usun(Long id) {
        rekordy.deleteById(id);
    }

    public double raport() {
        return rekordy.findAll().stream()
                .filter(r -> !"ANULOWANY".equals(r.getStatus()))
                .mapToDouble(WypozyczenieSprzetu::getKoszt)
                .sum();
    }

    private void sprawdz(LocalDate od, LocalDate doDaty, int ilosc) {
        if (od == null || doDaty == null || !od.isBefore(doDaty))
            throw new IllegalArgumentException("Data końcowa musi być późniejsza");
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
    }
}
