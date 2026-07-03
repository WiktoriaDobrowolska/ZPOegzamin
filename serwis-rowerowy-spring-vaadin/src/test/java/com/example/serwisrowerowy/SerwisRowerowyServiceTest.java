package com.example.serwisrowerowy;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.serwisrowerowy.model.*;
import com.example.serwisrowerowy.repository.*;
import com.example.serwisrowerowy.service.SerwisRowerowyService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.mockito.*;
import org.mockito.junit.jupiter.*;

import java.time.LocalDateTime;
import java.util.*;

@ExtendWith(MockitoExtension.class)
class SerwisRowerowyServiceTest {
    @Mock StanowiskoRoweroweRepository z;
    @Mock ZgloszenieSerwisoweRepository r;
    @InjectMocks SerwisRowerowyService s;

    @Test
    void kosztBezRabatuJestPoprawny() {
        StanowiskoRowerowe x = zasob(1L, 100, 5);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        assertEquals(200.0, s.obliczKoszt(x, od, od.plusHours(2), 1));
    }

    @Test
    void dlugiTerminMaRabat() {
        StanowiskoRowerowe x = zasob(1L, 100, 5);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        assertEquals(640.0, s.obliczKoszt(x, od, od.plusHours(8), 1));
    }

    @Test
    void aktywnyRekordBlokuje() {
        StanowiskoRowerowe x = zasob(1L, 10, 1);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusHours(2), "AKTYWNY")));
        assertTrue(s.dostepne(od, od.plusHours(2), 1).isEmpty());
    }

    @Test
    void anulowanyNieBlokuje() {
        StanowiskoRowerowe x = zasob(1L, 10, 1);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusHours(2), "ANULOWANY")));
        assertEquals(1, s.dostepne(od, od.plusHours(2), 1).size());
    }

    private StanowiskoRowerowe zasob(Long id, double cena, int l) {
        StanowiskoRowerowe x = new StanowiskoRowerowe();
        x.setId(id);
        x.setNazwa("Test");
        x.setCenaJednostkowa(cena);
        x.setLiczbaDostepnych(l);
        x.setAktywny(true);
        return x;
    }

    private ZgloszenieSerwisowe rek(
            StanowiskoRowerowe x, LocalDateTime od, LocalDateTime doo, String st) {
        ZgloszenieSerwisowe r = new ZgloszenieSerwisowe();
        r.setStanowiskoRowerowe(x);
        r.setDataOd(od);
        r.setDataDo(doo);
        r.setIlosc(1);
        r.setStatus(st);
        return r;
    }
}
