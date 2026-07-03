package com.example.narzedzia.controller;

import java.time.LocalDate;

public record WypozyczenieNarzedziaRequest(
        Long zasobId, LocalDate dataOd, LocalDate dataDo, int ilosc) {}
