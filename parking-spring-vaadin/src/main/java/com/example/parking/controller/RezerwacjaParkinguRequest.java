package com.example.parking.controller;

import java.time.LocalDate;

public record RezerwacjaParkinguRequest(
        Long zasobId, LocalDate dataOd, LocalDate dataDo, int ilosc) {}
