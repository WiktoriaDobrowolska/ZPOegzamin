package com.example.catering;

import com.example.catering.model.Alergen;
import com.example.catering.model.Dieta;
import com.example.catering.model.ZamowienieDiety;
import com.example.catering.repository.DietaRepository;
import com.example.catering.repository.ZamowienieDietyRepository;
import com.example.catering.service.CateringService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CateringServiceTest {
    @Mock
    private DietaRepository dietaRepository;
    @Mock
    private ZamowienieDietyRepository zamowienieRepository;
    @InjectMocks
    private CateringService service;

    @Test
    void powinienWybracDieteNajblizszaKaloriom() {
        Dieta dieta1500 = dieta("1500", 1500, 50);
        Dieta dieta1900 = dieta("1900", 1900, 60);
        when(dietaRepository.findAll()).thenReturn(List.of(dieta1500, dieta1900));

        Dieta wynik = service.wybierzNajlepszaDiete(1800, false, false, false, Set.of());

        assertEquals("1900", wynik.getNazwa());
    }

    @Test
    void powinienOdrzucicDieteZWykluczonymAlergenem() {
        Alergen orzechy = new Alergen();
        orzechy.setId(1L);
        Dieta zOrzechami = dieta("Z orzechami", 1800, 50);
        zOrzechami.setAlergeny(Set.of(orzechy));
        Dieta bezOrzechow = dieta("Bez orzechów", 1700, 55);
        when(dietaRepository.findAll()).thenReturn(List.of(zOrzechami, bezOrzechow));

        List<Dieta> wynik = service.dopasujDiety(1800, false, false, false, Set.of(1L));

        assertEquals(List.of(bezOrzechow), wynik);
    }

    @Test
    void powinienPoliczycCeneZamowienia() {
        Dieta dieta = dieta("Testowa", 1800, 60);
        double wynik = service.obliczCene(
                dieta, LocalDate.of(2026, 7, 1), LocalDate.of(2026, 7, 5));
        assertEquals(300, wynik);
    }

    @Test
    void anulowaneZamowienieNieLiczySieDoPrzychodu() {
        ZamowienieDiety aktywne = zamowienie("AKTYWNE", 300);
        ZamowienieDiety anulowane = zamowienie("ANULOWANE", 500);
        when(zamowienieRepository.findAll()).thenReturn(List.of(aktywne, anulowane));
        assertEquals(300, service.obliczPrzychod());
    }

    @Test
    void raportPrzychoduSumujeTylkoAktywneZamowienia() {
        ZamowienieDiety pierwsze = zamowienie("AKTYWNE", 200);
        ZamowienieDiety drugie = zamowienie("AKTYWNE", 150);
        ZamowienieDiety anulowane = zamowienie("ANULOWANE", 900);
        when(zamowienieRepository.findAll()).thenReturn(List.of(pierwsze, drugie, anulowane));
        assertEquals(350, service.obliczPrzychod());
    }

    private Dieta dieta(String nazwa, int kalorie, double cena) {
        Dieta dieta = new Dieta();
        dieta.setNazwa(nazwa);
        dieta.setKalorie(kalorie);
        dieta.setCenaZaDzien(cena);
        return dieta;
    }

    private ZamowienieDiety zamowienie(String status, double cena) {
        ZamowienieDiety zamowienie = new ZamowienieDiety();
        zamowienie.setStatus(status);
        zamowienie.setCenaKoncowa(cena);
        return zamowienie;
    }
}
