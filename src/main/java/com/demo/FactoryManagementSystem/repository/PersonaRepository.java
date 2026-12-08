package com.demo.FactoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.FactoryManagementSystem.entity.Persona;


@Repository
public interface PersonaRepository extends JpaRepository<Persona, Integer> {

}
