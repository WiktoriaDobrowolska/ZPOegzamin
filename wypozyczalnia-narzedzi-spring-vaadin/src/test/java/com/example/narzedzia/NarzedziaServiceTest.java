package com.example.narzedzia;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.narzedzia.model.*;
import com.example.narzedzia.repository.*;
import com.example.narzedzia.service.NarzedziaService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.mockito.*;
import org.mockito.junit.jupiter.*;

import java.time.LocalDate;
import java.util.*;

@ExtendWith(MockitoExtension.class)
class NarzedziaServiceTest {
    @Mock NarzedzieRepository z;
    @Mock WypozyczenieNarzedziaRepository r;
    @InjectMocks NarzedziaService s;

    @Test
    void kosztBezRabatuJestPoprawny() {
        Narzedzie x = zasob(1L, 100, 5);
        LocalDate od = LocalDate.of(2026, 7, 10);
        assertEquals(300.0, s.obliczKoszt(x, od, od.plusDays(2), 1));
    }

    @Test
    void dlugiTerminMaRabat() {
        Narzedzie x = zasob(1L, 100, 5);
        LocalDate od = LocalDate.of(2026, 7, 10);
        assertEquals(640.0, s.obliczKoszt(x, od, od.plusDays(7), 1));
    }

    @Test
    void aktywnyRekordBlokuje() {
        Narzedzie x = zasob(1L, 10, 1);
        LocalDate od = LocalDate.of(2026, 7, 10);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusDays(2), "AKTYWNY")));
        assertTrue(s.dostepne(od, od.plusDays(2), 1).isEmpty());
    }

    @Test
    void anulowanyNieBlokuje() {
        Narzedzie x = zasob(1L, 10, 1);
        LocalDate od = LocalDate.of(2026, 7, 10);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusDays(2), "ANULOWANY")));
        assertEquals(1, s.dostepne(od, od.plusDays(2), 1).size());
    }

    private Narzedzie zasob(Long id, double cena, int l) {
        Narzedzie x = new Narzedzie();
        x.setId(id);
        x.setNazwa("Test");
        x.setCenaJednostkowa(cena);
        x.setLiczbaDostepnych(l);
        x.setAktywny(true);
        return x;
    }

    private WypozyczenieNarzedzia rek(Narzedzie x, LocalDate od, LocalDate doo, String st) {
        WypozyczenieNarzedzia r = new WypozyczenieNarzedzia();
        r.setNarzedzie(x);
        r.setDataOd(od);
        r.setDataDo(doo);
        r.setIlosc(1);
        r.setStatus(st);
        return r;
    }
}
