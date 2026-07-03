package com.example.bank.controller;

public record TransakcjaRequest(Long kontoId, String typ, double kwota) {}
