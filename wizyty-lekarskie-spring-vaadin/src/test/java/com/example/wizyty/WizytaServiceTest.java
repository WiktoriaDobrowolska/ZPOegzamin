package com.example.wizyty;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.wizyty.model.*;
import com.example.wizyty.repository.*;
import com.example.wizyty.service.WizytaService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.mockito.*;
import org.mockito.junit.jupiter.*;

import java.time.LocalDateTime;
import java.util.*;

@ExtendWith(MockitoExtension.class)
class WizytaServiceTest {
    @Mock LekarzRepository z;
    @Mock WizytaRepository r;
    @InjectMocks WizytaService s;

    @Test
    void kosztBezRabatuJestPoprawny() {
        Lekarz x = zasob(1L, 100, 5);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        assertEquals(200.0, s.obliczKoszt(x, od, od.plusHours(2), 1));
    }

    @Test
    void dlugiTerminMaRabat() {
        Lekarz x = zasob(1L, 100, 5);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        assertEquals(640.0, s.obliczKoszt(x, od, od.plusHours(8), 1));
    }

    @Test
    void aktywnyRekordBlokuje() {
        Lekarz x = zasob(1L, 10, 1);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusHours(2), "AKTYWNY")));
        assertTrue(s.dostepne(od, od.plusHours(2), 1).isEmpty());
    }

    @Test
    void anulowanyNieBlokuje() {
        Lekarz x = zasob(1L, 10, 1);
        LocalDateTime od = LocalDateTime.of(2026, 7, 10, 10, 0);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusHours(2), "ANULOWANY")));
        assertEquals(1, s.dostepne(od, od.plusHours(2), 1).size());
    }

    private Lekarz zasob(Long id, double cena, int l) {
        Lekarz x = new Lekarz();
        x.setId(id);
        x.setNazwa("Test");
        x.setCenaJednostkowa(cena);
        x.setLiczbaDostepnych(l);
        x.setAktywny(true);
        return x;
    }

    private Wizyta rek(Lekarz x, LocalDateTime od, LocalDateTime doo, String st) {
        Wizyta r = new Wizyta();
        r.setLekarz(x);
        r.setDataOd(od);
        r.setDataDo(doo);
        r.setIlosc(1);
        r.setStatus(st);
        return r;
    }
}
