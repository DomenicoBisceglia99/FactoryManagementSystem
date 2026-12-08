package com.demo.FactoryManagementSystem.service;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.repository.PersonaRepository;

@Service
public class PersonaService {
	
	private final PersonaRepository repository;
	
	public PersonaService(PersonaRepository repository) {
		this.repository = repository;
	}
	
}
