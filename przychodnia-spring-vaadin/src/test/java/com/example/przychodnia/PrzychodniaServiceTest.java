package com.example.przychodnia;

import static org.junit.jupiter.api.Assertions.*;

import com.example.przychodnia.model.*;
import com.example.przychodnia.repository.*;
import com.example.przychodnia.service.PrzychodniaService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.*;
import java.util.*;

@ExtendWith(MockitoExtension.class)
class PrzychodniaServiceTest {
    @Mock PacjentRepository p;
    @Mock ZgloszeniePacjentaRepository z;
    @InjectMocks PrzychodniaService s;

    @Test
    void pilnyJestPierwszy() {
        assertTrue(s.kolejka(List.of(x(20, false, 1), x(20, true, 2))).get(0).isPilne());
    }

    @Test
    void starszyMaPierwszenstwo() {
        assertEquals(
                70,
                s.kolejka(List.of(x(20, false, 1), x(70, false, 2))).get(0).getPacjent().getWiek());
    }

    @Test
    void wczesniejszeMaPierwszenstwo() {
        assertEquals(
                1,
                s.kolejka(List.of(x(20, false, 2), x(20, false, 1)))
                        .get(0)
                        .getCzasZgloszenia()
                        .getHour());
    }

    @Test
    void anulowaneNieTrafia() {
        ZgloszeniePacjenta x = x(20, false, 1);
        x.setStatus("ANULOWANY");
        assertTrue(s.kolejka(List.of(x)).isEmpty());
    }

    @Test
    void wybieraNastepnego() {
        assertNotNull(s.nastepny(List.of(x(20, false, 1))));
    }

    private ZgloszeniePacjenta x(int w, boolean p, int h) {
        Pacjent a = new Pacjent();
        a.setWiek(w);
        ZgloszeniePacjenta x = new ZgloszeniePacjenta();
        x.setPacjent(a);
        x.setPilne(p);
        x.setStatus("OCZEKUJE");
        x.setCzasZgloszenia(LocalDateTime.of(2026, 1, 1, h, 0));
        return x;
    }
}
