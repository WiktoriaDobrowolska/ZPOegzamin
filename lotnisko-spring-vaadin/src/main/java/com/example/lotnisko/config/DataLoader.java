package com.example.lotnisko.config;

import com.example.lotnisko.model.Bilet;
import com.example.lotnisko.model.TypBiletu;
import com.example.lotnisko.repository.BiletRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final BiletRepository bilety;

    public DataLoader(BiletRepository bilety) {
        this.bilety = bilety;
    }

    @Override
    public void run(String... args) {
        if (bilety.count() == 0) {
            Bilet bilet = new Bilet();
            bilet.setNumer("LO123");
            bilet.setTyp(TypBiletu.ECONOMY);
            bilet.setNazwaUzytkownika("klient");
            bilet.setImiePasazera("Jan");
            bilety.save(bilet);
        }
    }
}
