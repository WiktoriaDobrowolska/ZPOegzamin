package com.example.pralnia.controller;

import java.time.LocalDate;

public record ZleceniePraniaRequest(Long zasobId, LocalDate dataOd, LocalDate dataDo, int ilosc) {}
