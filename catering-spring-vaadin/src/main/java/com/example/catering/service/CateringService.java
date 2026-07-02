package com.example.catering.service;

import com.example.catering.model.Alergen;
import com.example.catering.model.Dieta;
import com.example.catering.model.ZamowienieDiety;
import com.example.catering.repository.DietaRepository;
import com.example.catering.repository.ZamowienieDietyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CateringService {
    private final DietaRepository dietaRepository;
    private final ZamowienieDietyRepository zamowienieRepository;

    public CateringService(DietaRepository dietaRepository,
                            ZamowienieDietyRepository zamowienieRepository) {
        this.dietaRepository = dietaRepository;
        this.zamowienieRepository = zamowienieRepository;
    }

    public List<Dieta> pobierzDiety() {
        return dietaRepository.findAll();
    }

    public List<ZamowienieDiety> pobierzWszystkieZamowienia() {
        return zamowienieRepository.findAll();
    }

    public List<ZamowienieDiety> pobierzZamowieniaUzytkownika(String nazwaUzytkownika) {
        return zamowienieRepository.findAll().stream()
                .filter(zamowienie -> nazwaUzytkownika.equals(zamowienie.getNazwaUzytkownika()))
                .toList();
    }

    public List<Dieta> dopasujDiety(int wymaganeKalorie,
                                    boolean wymaganeWege,
                                    boolean wymaganeBezGlutenu,
                                    boolean wymaganeBezLaktozy,
                                    Set<Long> wykluczoneAlergeny) {
        Set<Long> bezpieczneId = wykluczoneAlergeny == null ? Set.of() : wykluczoneAlergeny;

        return dietaRepository.findAll().stream()
                .filter(dieta -> !wymaganeWege || dieta.isWege())
                .filter(dieta -> !wymaganeBezGlutenu || dieta.isBezGlutenu())
                .filter(dieta -> !wymaganeBezLaktozy || dieta.isBezLaktozy())
                .filter(dieta -> dieta.getAlergeny().stream()
                        .map(Alergen::getId)
                        .noneMatch(bezpieczneId::contains))
                .sorted(Comparator.comparingInt(
                        dieta -> Math.abs(dieta.getKalorie() - wymaganeKalorie)))
                .toList();
    }

    public Dieta wybierzNajlepszaDiete(int wymaganeKalorie,
                                       boolean wymaganeWege,
                                       boolean wymaganeBezGlutenu,
                                       boolean wymaganeBezLaktozy,
                                       Set<Long> wykluczoneAlergeny) {
        return dopasujDiety(
                wymaganeKalorie,
                wymaganeWege,
                wymaganeBezGlutenu,
                wymaganeBezLaktozy,
                wykluczoneAlergeny
        ).stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Brak diety spełniającej wymagania"));
    }

    public long obliczLiczbeDni(LocalDate dataOd, LocalDate dataDo) {
        if (dataOd == null || dataDo == null) {
            throw new RuntimeException("Daty nie mogą być puste");
        }
        if (dataDo.isBefore(dataOd)) {
            throw new RuntimeException("Data końca nie może być przed datą początku");
        }
        return ChronoUnit.DAYS.between(dataOd, dataDo) + 1;
    }

    public double obliczCene(Dieta dieta, LocalDate dataOd, LocalDate dataDo) {
        return obliczLiczbeDni(dataOd, dataDo) * dieta.getCenaZaDzien();
    }

    public ZamowienieDiety utworzZamowienie(String nazwaUzytkownika,
                                            int wymaganeKalorie,
                                            boolean wege,
                                            boolean bezGlutenu,
                                            boolean bezLaktozy,
                                            Set<Long> wykluczoneAlergeny,
                                            LocalDate dataOd,
                                            LocalDate dataDo) {
        Dieta dieta = wybierzNajlepszaDiete(
                wymaganeKalorie, wege, bezGlutenu, bezLaktozy, wykluczoneAlergeny);

        ZamowienieDiety zamowienie = new ZamowienieDiety();
        zamowienie.setNazwaUzytkownika(nazwaUzytkownika);
        zamowienie.setDieta(dieta);
        zamowienie.setDataOd(dataOd);
        zamowienie.setDataDo(dataDo);
        zamowienie.setCenaKoncowa(obliczCene(dieta, dataOd, dataDo));
        zamowienie.setStatus("AKTYWNE");
        return zamowienieRepository.save(zamowienie);
    }

    public ZamowienieDiety anuluj(Long id) {
        ZamowienieDiety zamowienie = zamowienieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono zamówienia"));
        zamowienie.setStatus("ANULOWANE");
        return zamowienieRepository.save(zamowienie);
    }

    public void usun(Long id) {
        zamowienieRepository.deleteById(id);
    }

    public double obliczPrzychod() {
        return zamowienieRepository.findAll().stream()
                .filter(zamowienie -> !"ANULOWANE".equals(zamowienie.getStatus()))
                .mapToDouble(ZamowienieDiety::getCenaKoncowa)
                .sum();
    }

    public Map<String, Double> raportPrzychoduWedlugDiet() {
        return zamowienieRepository.findAll().stream()
                .filter(zamowienie -> !"ANULOWANE".equals(zamowienie.getStatus()))
                .collect(Collectors.groupingBy(
                        zamowienie -> zamowienie.getDieta().getNazwa(),
                        Collectors.summingDouble(ZamowienieDiety::getCenaKoncowa)
                ));
    }
}
