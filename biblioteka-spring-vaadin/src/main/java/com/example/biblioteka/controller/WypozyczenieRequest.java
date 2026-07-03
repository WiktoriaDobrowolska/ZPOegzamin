package com.example.biblioteka.controller;

import java.time.LocalDate;

public record WypozyczenieRequest(Long zasobId, LocalDate dataOd, LocalDate dataDo, int ilosc) {}
