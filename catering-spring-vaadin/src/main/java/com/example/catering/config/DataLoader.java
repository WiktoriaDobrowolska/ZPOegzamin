package com.example.catering.config;

import com.example.catering.model.Alergen;
import com.example.catering.model.Dieta;
import com.example.catering.model.ZamowienieDiety;
import com.example.catering.repository.AlergenRepository;
import com.example.catering.repository.DietaRepository;
import com.example.catering.repository.ZamowienieDietyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {
    private final AlergenRepository alergenRepository;
    private final DietaRepository dietaRepository;
    private final ZamowienieDietyRepository zamowienieRepository;

    public DataLoader(AlergenRepository alergenRepository,
                      DietaRepository dietaRepository,
                      ZamowienieDietyRepository zamowienieRepository) {
        this.alergenRepository = alergenRepository;
        this.dietaRepository = dietaRepository;
        this.zamowienieRepository = zamowienieRepository;
    }

    @Override
    public void run(String... args) {
        Alergen orzechy = new Alergen();
        orzechy.setNazwa("Orzechy");
        Alergen nabial = new Alergen();
        nabial.setNazwa("Nabiał");
        alergenRepository.saveAll(List.of(orzechy, nabial));

        Dieta standard = dieta("Standard 1800", 1800, 65, false, false, false, Set.of(nabial));
        Dieta wege = dieta("Wege 1700", 1700, 70, true, true, false, Set.of(nabial));
        Dieta fit = dieta("Fit bez alergenów 2000", 2000, 78, false, true, true, Set.of());
        dietaRepository.saveAll(List.of(standard, wege, fit));

        ZamowienieDiety zamowienie = new ZamowienieDiety();
        zamowienie.setNazwaUzytkownika("klient");
        zamowienie.setDieta(standard);
        zamowienie.setDataOd(LocalDate.now().plusDays(1));
        zamowienie.setDataDo(LocalDate.now().plusDays(5));
        zamowienie.setCenaKoncowa(325);
        zamowienie.setStatus("AKTYWNE");
        zamowienieRepository.save(zamowienie);
    }

    private Dieta dieta(String nazwa, int kalorie, double cena,
                        boolean wege, boolean bezGlutenu, boolean bezLaktozy,
                        Set<Alergen> alergeny) {
        Dieta dieta = new Dieta();
        dieta.setNazwa(nazwa);
        dieta.setKalorie(kalorie);
        dieta.setCenaZaDzien(cena);
        dieta.setWege(wege);
        dieta.setBezGlutenu(bezGlutenu);
        dieta.setBezLaktozy(bezLaktozy);
        dieta.setAlergeny(alergeny);
        return dieta;
    }
}
