package com.example.silownia;

import static org.junit.jupiter.api.Assertions.*;

import com.example.silownia.model.*;
import com.example.silownia.repository.*;
import com.example.silownia.service.*;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.time.*;

class SilowniaServiceTest {
    SilowniaService s =
            new SilowniaService(
                    Mockito.mock(KlientSilowniRepository.class),
                    Mockito.mock(KarnetRepository.class),
                    Mockito.mock(WejscieRepository.class));

    @Test
    void rabatDlaDwudziestuWejsc() {
        assertEquals(161.5, s.obliczCene(30, 20));
    }

    @Test
    void aktywnyKarnetPozwalaWejsc() {
        Karnet k = k("AKTYWNY", 0, 5, 10, 1);
        assertTrue(s.moznaWejsc(k, LocalDate.now()));
    }

    @Test
    void wykorzystanyLimitBlokuje() {
        Karnet k = k("AKTYWNY", 0, 5, 2, 2);
        assertFalse(s.moznaWejsc(k, LocalDate.now()));
    }

    @Test
    void anulowanyBlokuje() {
        Karnet k = k("ANULOWANY", 0, 5, 10, 0);
        assertFalse(s.moznaWejsc(k, LocalDate.now()));
    }

    private Karnet k(String st, int od, int d, int limit, int wykorzystane) {
        Karnet k = new Karnet();
        k.setStatus(st);
        k.setDataOd(LocalDate.now().minusDays(od));
        k.setDataDo(LocalDate.now().plusDays(d));
        k.setLimitWejsc(limit);
        k.setWykorzystaneWejscia(wykorzystane);
        return k;
    }
}
