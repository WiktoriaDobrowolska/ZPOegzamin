package com.example.silownia.config;

import com.example.silownia.model.*;
import com.example.silownia.repository.*;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final KlientSilowniRepository r;

    public DataLoader(KlientSilowniRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            KlientSilowni k = new KlientSilowni();
            k.setNazwaUzytkownika("klient");
            k.setImie("Jan");
            r.save(k);
        }
    }
}
