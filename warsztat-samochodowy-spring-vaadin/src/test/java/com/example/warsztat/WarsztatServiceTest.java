package com.example.warsztat;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.warsztat.model.*;
import com.example.warsztat.repository.*;
import com.example.warsztat.service.WarsztatService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.mockito.*;
import org.mockito.junit.jupiter.*;

import java.time.LocalDateTime;
import java.util.*;

@ExtendWith(MockitoExtension.class)
class WarsztatServiceTest {
    @Mock StanowiskoSerwisoweRepository z;
    @Mock ZlecenieNaprawyRepository r;
    @InjectMocks WarsztatService s;

    @Test
    void kosztBezRabatuJestPoprawny() {
        StanowiskoSerwisowe x = zasob(1L, 100, 5);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        assertEquals(200.0, s.obliczKoszt(x, od, od.plusHours(2), 1));
    }

    @Test
    void dlugiTerminMaRabat() {
        StanowiskoSerwisowe x = zasob(1L, 100, 5);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        assertEquals(640.0, s.obliczKoszt(x, od, od.plusHours(8), 1));
    }

    @Test
    void aktywnyRekordBlokuje() {
        StanowiskoSerwisowe x = zasob(1L, 10, 1);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusHours(2), "AKTYWNY")));
        assertTrue(s.dostepne(od, od.plusHours(2), 1).isEmpty());
    }

    @Test
    void anulowanyNieBlokuje() {
        StanowiskoSerwisowe x = zasob(1L, 10, 1);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusHours(2), "ANULOWANY")));
        assertEquals(1, s.dostepne(od, od.plusHours(2), 1).size());
    }

    private StanowiskoSerwisowe zasob(Long id, double cena, int l) {
        StanowiskoSerwisowe x = new StanowiskoSerwisowe();
        x.setId(id);
        x.setNazwa("Test");
        x.setCenaJednostkowa(cena);
        x.setLiczbaDostepnych(l);
        x.setAktywny(true);
        return x;
    }

    private ZlecenieNaprawy rek(
            StanowiskoSerwisowe x, LocalDateTime od, LocalDateTime doo, String st) {
        ZlecenieNaprawy r = new ZlecenieNaprawy();
        r.setStanowiskoSerwisowe(x);
        r.setDataOd(od);
        r.setDataDo(doo);
        r.setIlosc(1);
        r.setStatus(st);
        return r;
    }
}
