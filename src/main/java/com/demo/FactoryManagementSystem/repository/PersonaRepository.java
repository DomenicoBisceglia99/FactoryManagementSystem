package com.demo.FactoryManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.FactoryManagementSystem.entity.Persona;


@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
	
	Persona findByCodiceFiscale(String codiceFiscale);
	
	List<Persona> findByCategoria(String categoria);
	
}
