package com.example.serwisrowerowy.controller;

import java.time.LocalDateTime;

public record ZgloszenieSerwisoweRequest(
        Long zasobId, LocalDateTime dataOd, LocalDateTime dataDo, int ilosc) {}
