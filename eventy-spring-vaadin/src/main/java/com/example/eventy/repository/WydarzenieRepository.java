package com.example.eventy.repository;

import com.example.eventy.model.Wydarzenie;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WydarzenieRepository extends JpaRepository<Wydarzenie, Long> {}
