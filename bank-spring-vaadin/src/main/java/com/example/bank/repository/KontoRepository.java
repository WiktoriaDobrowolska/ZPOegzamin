package com.example.bank.repository;

import com.example.bank.model.Konto;

import org.springframework.data.jpa.repository.JpaRepository;

public interface KontoRepository extends JpaRepository<Konto, Long> {}
