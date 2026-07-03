package com.example.podroze.controller;

import java.time.LocalDate;

public record RezerwacjaWycieczkiRequest(
        Long zasobId, LocalDate dataOd, LocalDate dataDo, int ilosc) {}
