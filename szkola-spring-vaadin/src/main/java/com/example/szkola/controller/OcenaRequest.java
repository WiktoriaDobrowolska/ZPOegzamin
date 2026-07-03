package com.example.szkola.controller;

public record OcenaRequest(Long uczenId, Long przedmiotId, double wartosc, int waga, String opis) {}
