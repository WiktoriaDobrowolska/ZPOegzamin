package com.example.lotnisko.controller;

import com.example.lotnisko.model.TypBiletu;

import java.util.List;

public record OdprawaRequest(
        String imie, String numer, TypBiletu typ, List<Double> wagi, boolean priorytet) {}
