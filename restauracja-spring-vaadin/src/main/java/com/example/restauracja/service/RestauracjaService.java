package com.example.restauracja.service;

import com.example.restauracja.model.*;
import com.example.restauracja.repository.*;

import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;
import java.util.stream.*;

@Service
public class RestauracjaService {
    private final StolikRepository stoliki;
    private final RezerwacjaStolikaRepository rezerwacje;

    public RestauracjaService(StolikRepository s, RezerwacjaStolikaRepository r) {
        stoliki = s;
        rezerwacje = r;
    }

    public List<Stolik> stoliki() {
        return stoliki.findAll();
    }

    public List<RezerwacjaStolika> wszystkie() {
        return rezerwacje.findAll();
    }

    public List<RezerwacjaStolika> moje(String u) {
        return rezerwacje.findAll().stream()
                .filter(r -> u.equals(r.getNazwaUzytkownika()))
                .toList();
    }

    public boolean kolizja(LocalDateTime no, LocalDateTime nd, LocalDateTime so, LocalDateTime sd) {
        return no.isBefore(sd) && nd.isAfter(so);
    }

    public Stolik najmniejszyWolny(
            List<Stolik> lista,
            List<RezerwacjaStolika> zajete,
            LocalDateTime od,
            LocalDateTime doo,
            int osoby) {
        return lista.stream()
                .filter(s -> s.getLiczbaMiejsc() >= osoby)
                .filter(
                        s ->
                                zajete.stream()
                                        .filter(r -> !"ANULOWANA".equals(r.getStatus()))
                                        .noneMatch(
                                                r ->
                                                        r.getStolik().equals(s)
                                                                && kolizja(
                                                                        od,
                                                                        doo,
                                                                        r.getDataOd(),
                                                                        r.getDataDo())))
                .min(Comparator.comparingInt(Stolik::getLiczbaMiejsc))
                .orElseThrow(() -> new RuntimeException("Brak wolnego stolika"));
    }

    public RezerwacjaStolika zarezerwuj(String u, LocalDateTime od, LocalDateTime doo, int osoby) {
        if (od == null || doo == null || !doo.isAfter(od))
            throw new RuntimeException("Podaj poprawny termin");
        Stolik s = najmniejszyWolny(stoliki.findAll(), rezerwacje.findAll(), od, doo, osoby);
        RezerwacjaStolika r = new RezerwacjaStolika();
        r.setNazwaUzytkownika(u);
        r.setDataOd(od);
        r.setDataDo(doo);
        r.setLiczbaOsob(osoby);
        r.setStolik(s);
        r.setStatus("AKTYWNA");
        return rezerwacje.save(r);
    }

    public RezerwacjaStolika anuluj(Long id) {
        RezerwacjaStolika r = rezerwacje.findById(id).orElseThrow();
        r.setStatus("ANULOWANA");
        return rezerwacje.save(r);
    }

    public void usun(Long id) {
        rezerwacje.deleteById(id);
    }

    public Map<String, Long> raport() {
        return rezerwacje.findAll().stream()
                .filter(r -> !"ANULOWANA".equals(r.getStatus()))
                .collect(
                        Collectors.groupingBy(
                                r -> r.getStolik().getNumer(), Collectors.counting()));
    }
}
