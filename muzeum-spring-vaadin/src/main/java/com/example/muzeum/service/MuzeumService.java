package com.example.muzeum.service;

import com.example.muzeum.model.*;
import com.example.muzeum.repository.*;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class MuzeumService {
    private final WystawaRepository zasoby;
    private final RezerwacjaBiletuRepository rekordy;

    public MuzeumService(WystawaRepository z, RezerwacjaBiletuRepository r) {
        zasoby = z;
        rekordy = r;
    }

    public List<Wystawa> wszystkieZasoby() {
        return zasoby.findAll().stream()
                .filter(Wystawa::isAktywny)
                .sorted(Comparator.comparingDouble(Wystawa::getCenaJednostkowa))
                .toList();
    }

    public boolean terminySieNakladaja(
            LocalDateTime od1, LocalDateTime do1, LocalDateTime od2, LocalDateTime do2) {
        return od1.isBefore(do2) && do1.isAfter(od2);
    }

    public List<Wystawa> dostepne(LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        List<RezerwacjaBiletu> aktywne =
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
                                                                    r.getWystawa().getId(),
                                                                    z.getId()))
                                            .mapToInt(RezerwacjaBiletu::getIlosc)
                                            .sum();
                            return zajete + ilosc <= z.getLiczbaDostepnych();
                        })
                .toList();
    }

    public double obliczKoszt(Wystawa z, LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        double n = Math.max(1.0, Duration.between(od, doDaty).toMinutes() / 60.0);
        double rabat = n >= 7 ? 0.20 : n >= 4 ? 0.10 : 0;
        return Math.round(n * z.getCenaJednostkowa() * ilosc * (1 - rabat) * 100.0) / 100.0;
    }

    public RezerwacjaBiletu utworz(
            String u, Long id, LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        Wystawa z =
                zasoby.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zasobu"));
        if (dostepne(od, doDaty, ilosc).stream().noneMatch(x -> Objects.equals(x.getId(), id)))
            throw new IllegalStateException("Wybrany zasób nie jest dostępny");
        RezerwacjaBiletu r = new RezerwacjaBiletu();
        r.setNazwaUzytkownika(u);
        r.setWystawa(z);
        r.setDataOd(od);
        r.setDataDo(doDaty);
        r.setIlosc(ilosc);
        r.setKoszt(obliczKoszt(z, od, doDaty, ilosc));
        r.setStatus("AKTYWNY");
        return rekordy.save(r);
    }

    public List<RezerwacjaBiletu> wszystkie() {
        return rekordy.findAll().stream()
                .sorted(Comparator.comparing(RezerwacjaBiletu::getDataOd))
                .toList();
    }

    public List<RezerwacjaBiletu> moje(String u) {
        return wszystkie().stream().filter(r -> u.equals(r.getNazwaUzytkownika())).toList();
    }

    public RezerwacjaBiletu anuluj(Long id) {
        RezerwacjaBiletu r = rekordy.findById(id).orElseThrow();
        r.setStatus("ANULOWANY");
        return rekordy.save(r);
    }

    public void usun(Long id) {
        rekordy.deleteById(id);
    }

    public double raport() {
        return rekordy.findAll().stream()
                .filter(r -> !"ANULOWANY".equals(r.getStatus()))
                .mapToDouble(RezerwacjaBiletu::getKoszt)
                .sum();
    }

    private void sprawdz(LocalDateTime od, LocalDateTime doDaty, int ilosc) {
        if (od == null || doDaty == null || !od.isBefore(doDaty))
            throw new IllegalArgumentException("Data końcowa musi być późniejsza");
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
    }
}
