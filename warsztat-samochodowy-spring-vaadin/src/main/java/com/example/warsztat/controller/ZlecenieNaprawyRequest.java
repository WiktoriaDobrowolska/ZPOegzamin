package com.example.warsztat.controller;

import java.time.LocalDateTime;

public record ZlecenieNaprawyRequest(
        Long zasobId, LocalDateTime dataOd, LocalDateTime dataDo, int ilosc) {}
