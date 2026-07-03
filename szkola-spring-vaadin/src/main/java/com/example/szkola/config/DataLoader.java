package com.example.szkola.config;

import com.example.szkola.model.*;
import com.example.szkola.repository.*;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final UczenRepository u;
    private final PrzedmiotRepository p;

    public DataLoader(UczenRepository u, PrzedmiotRepository p) {
        this.u = u;
        this.p = p;
    }

    public void run(String... a) {
        if (u.count() == 0) {
            Uczen x = new Uczen();
            x.setNazwaUzytkownika("klient");
            x.setImieINazwisko("Jan Kowalski");
            u.save(x);
        }
        if (p.count() == 0) {
            p.save(x("Matematyka"));
            p.save(x("Informatyka"));
            p.save(x("Język polski"));
        }
    }

    private Przedmiot x(String n) {
        Przedmiot p = new Przedmiot();
        p.setNazwa(n);
        return p;
    }
}
