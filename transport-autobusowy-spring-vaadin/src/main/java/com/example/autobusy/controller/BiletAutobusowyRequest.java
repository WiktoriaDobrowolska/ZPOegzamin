package com.example.autobusy.controller;

import java.time.LocalDateTime;

public record BiletAutobusowyRequest(
        Long zasobId, LocalDateTime dataOd, LocalDateTime dataDo, int ilosc) {}
