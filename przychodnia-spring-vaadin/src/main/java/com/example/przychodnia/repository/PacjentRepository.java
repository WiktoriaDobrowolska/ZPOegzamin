package com.example.przychodnia.repository;

import com.example.przychodnia.model.Pacjent;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PacjentRepository extends JpaRepository<Pacjent, Long> {}
