package com.example.podroze.service;

import com.example.podroze.model.*;
import com.example.podroze.repository.*;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class PodrozeService {
    private final WycieczkaRepository zasoby;
    private final RezerwacjaWycieczkiRepository rekordy;

    public PodrozeService(WycieczkaRepository z, RezerwacjaWycieczkiRepository r) {
        zasoby = z;
        rekordy = r;
    }

    public List<Wycieczka> wszystkieZasoby() {
        return zasoby.findAll().stream()
                .filter(Wycieczka::isAktywny)
                .sorted(Comparator.comparingDouble(Wycieczka::getCenaJednostkowa))
                .toList();
    }

    public boolean terminySieNakladaja(LocalDate od1, LocalDate do1, LocalDate od2, LocalDate do2) {
        return od1.isBefore(do2) && do1.isAfter(od2);
    }

    public List<Wycieczka> dostepne(LocalDate od, LocalDate doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        List<RezerwacjaWycieczki> aktywne =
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
                                                                    r.getWycieczka().getId(),
                                                                    z.getId()))
                                            .mapToInt(RezerwacjaWycieczki::getIlosc)
                                            .sum();
                            return zajete + ilosc <= z.getLiczbaDostepnych();
                        })
                .toList();
    }

    public double obliczKoszt(Wycieczka z, LocalDate od, LocalDate doDaty, int ilosc) {
        sprawdz(od, doDaty, ilosc);
        double n = ChronoUnit.DAYS.between(od, doDaty) + 1;
        double rabat = n >= 7 ? 0.20 : n >= 4 ? 0.10 : 0;
        return Math.round(n * z.getCenaJednostkowa() * ilosc * (1 - rabat) * 100.0) / 100.0;
    }

    public RezerwacjaWycieczki utworz(
            String u, Long id, LocalDate od, LocalDate doDaty, int ilosc) {
        Wycieczka z =
                zasoby.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zasobu"));
        if (dostepne(od, doDaty, ilosc).stream().noneMatch(x -> Objects.equals(x.getId(), id)))
            throw new IllegalStateException("Wybrany zasób nie jest dostępny");
        RezerwacjaWycieczki r = new RezerwacjaWycieczki();
        r.setNazwaUzytkownika(u);
        r.setWycieczka(z);
        r.setDataOd(od);
        r.setDataDo(doDaty);
        r.setIlosc(ilosc);
        r.setKoszt(obliczKoszt(z, od, doDaty, ilosc));
        r.setStatus("AKTYWNY");
        return rekordy.save(r);
    }

    public List<RezerwacjaWycieczki> wszystkie() {
        return rekordy.findAll().stream()
                .sorted(Comparator.comparing(RezerwacjaWycieczki::getDataOd))
                .toList();
    }

    public List<RezerwacjaWycieczki> moje(String u) {
        return wszystkie().stream().filter(r -> u.equals(r.getNazwaUzytkownika())).toList();
    }

    public RezerwacjaWycieczki anuluj(Long id) {
        RezerwacjaWycieczki r = rekordy.findById(id).orElseThrow();
        r.setStatus("ANULOWANY");
        return rekordy.save(r);
    }

    public void usun(Long id) {
        rekordy.deleteById(id);
    }

    public double raport() {
        return rekordy.findAll().stream()
                .filter(r -> !"ANULOWANY".equals(r.getStatus()))
                .mapToDouble(RezerwacjaWycieczki::getKoszt)
                .sum();
    }

    private void sprawdz(LocalDate od, LocalDate doDaty, int ilosc) {
        if (od == null || doDaty == null || !od.isBefore(doDaty))
            throw new IllegalArgumentException("Data końcowa musi być późniejsza");
        if (ilosc < 1) throw new IllegalArgumentException("Ilość musi być dodatnia");
    }
}
