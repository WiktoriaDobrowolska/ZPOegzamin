package com.example.bank.repository;

import com.example.bank.model.Transakcja;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransakcjaRepository extends JpaRepository<Transakcja, Long> {}
