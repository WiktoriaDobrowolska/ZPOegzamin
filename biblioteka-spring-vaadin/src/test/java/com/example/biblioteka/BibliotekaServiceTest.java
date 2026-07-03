package com.example.biblioteka;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.biblioteka.model.*;
import com.example.biblioteka.repository.*;
import com.example.biblioteka.service.BibliotekaService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.mockito.*;
import org.mockito.junit.jupiter.*;

import java.time.LocalDate;
import java.util.*;

@ExtendWith(MockitoExtension.class)
class BibliotekaServiceTest {
    @Mock KsiazkaRepository z;
    @Mock WypozyczenieRepository r;
    @InjectMocks BibliotekaService s;

    @Test
    void kosztBezRabatuJestPoprawny() {
        Ksiazka x = zasob(1L, 100, 5);
        LocalDate od = LocalDate.of(2026, 7, 10);
        assertEquals(300.0, s.obliczKoszt(x, od, od.plusDays(2), 1));
    }

    @Test
    void dlugiTerminMaRabat() {
        Ksiazka x = zasob(1L, 100, 5);
        LocalDate od = LocalDate.of(2026, 7, 10);
        assertEquals(640.0, s.obliczKoszt(x, od, od.plusDays(7), 1));
    }

    @Test
    void aktywnyRekordBlokuje() {
        Ksiazka x = zasob(1L, 10, 1);
        LocalDate od = LocalDate.of(2026, 7, 10);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusDays(2), "AKTYWNY")));
        assertTrue(s.dostepne(od, od.plusDays(2), 1).isEmpty());
    }

    @Test
    void anulowanyNieBlokuje() {
        Ksiazka x = zasob(1L, 10, 1);
        LocalDate od = LocalDate.of(2026, 7, 10);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusDays(2), "ANULOWANY")));
        assertEquals(1, s.dostepne(od, od.plusDays(2), 1).size());
    }

    private Ksiazka zasob(Long id, double cena, int l) {
        Ksiazka x = new Ksiazka();
        x.setId(id);
        x.setNazwa("Test");
        x.setCenaJednostkowa(cena);
        x.setLiczbaDostepnych(l);
        x.setAktywny(true);
        return x;
    }

    private Wypozyczenie rek(Ksiazka x, LocalDate od, LocalDate doo, String st) {
        Wypozyczenie r = new Wypozyczenie();
        r.setKsiazka(x);
        r.setDataOd(od);
        r.setDataDo(doo);
        r.setIlosc(1);
        r.setStatus(st);
        return r;
    }
}
