package com.example.przychodnia.config;

import com.example.przychodnia.model.Pacjent;
import com.example.przychodnia.model.ZgloszeniePacjenta;
import com.example.przychodnia.repository.PacjentRepository;
import com.example.przychodnia.repository.ZgloszeniePacjentaRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {
    private final PacjentRepository pacjenci;
    private final ZgloszeniePacjentaRepository zgloszenia;

    public DataLoader(PacjentRepository pacjenci, ZgloszeniePacjentaRepository zgloszenia) {
        this.pacjenci = pacjenci;
        this.zgloszenia = zgloszenia;
    }

    @Override
    public void run(String... args) {
        if (zgloszenia.count() == 0) {
            Pacjent pacjent = new Pacjent();
            pacjent.setNazwaUzytkownika("klient");
            pacjent.setImie("Jan");
            pacjent.setWiek(35);
            pacjenci.save(pacjent);

            ZgloszeniePacjenta zgloszenie = new ZgloszeniePacjenta();
            zgloszenie.setPacjent(pacjent);
            zgloszenie.setObjawy("Ból gardła");
            zgloszenie.setPilne(false);
            zgloszenie.setCzasZgloszenia(LocalDateTime.now());
            zgloszenie.setStatus("OCZEKUJE");
            zgloszenia.save(zgloszenie);
        }
    }
}
