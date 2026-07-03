package com.example.restauracja.config;

import com.example.restauracja.model.Stolik;
import com.example.restauracja.repository.StolikRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final StolikRepository stoliki;

    public DataLoader(StolikRepository stoliki) {
        this.stoliki = stoliki;
    }

    @Override
    public void run(String... args) {
        if (stoliki.count() == 0) {
            stoliki.saveAll(List.of(stolik("1", 2), stolik("2", 4), stolik("3", 6)));
        }
    }

    private Stolik stolik(String numer, int liczbaMiejsc) {
        Stolik stolik = new Stolik();
        stolik.setNumer(numer);
        stolik.setLiczbaMiejsc(liczbaMiejsc);
        return stolik;
    }
}
