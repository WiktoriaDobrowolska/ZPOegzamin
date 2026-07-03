package com.example.schronisko;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.schronisko.model.*;
import com.example.schronisko.repository.*;
import com.example.schronisko.service.*;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;

class SchroniskoServiceTest {
    ZwierzeRepository z = mock(ZwierzeRepository.class);
    AdopcjaRepository a = mock(AdopcjaRepository.class);
    SchroniskoService s = new SchroniskoService(z, a);

    @Test
    void zgodnyRozmiarIWiekDajeStoPunktow() {
        assertEquals(100, s.wynik(x("MALY", 2), "MALY", 5));
    }

    @Test
    void polecaNajlepszeDopasowanie() {
        Zwierze g = x("DUZY", 8), d = x("MALY", 2);
        when(z.findAll()).thenReturn(List.of(g, d));
        assertSame(d, s.polecane("MALY", 5).get(0));
    }

    @Test
    void adoptowaneJestPomijane() {
        Zwierze x = x("MALY", 2);
        x.setAdoptowane(true);
        when(z.findAll()).thenReturn(List.of(x));
        assertTrue(s.polecane("MALY", 5).isEmpty());
    }

    private Zwierze x(String r, int w) {
        Zwierze z = new Zwierze();
        z.setRozmiar(r);
        z.setWiek(w);
        return z;
    }
}
