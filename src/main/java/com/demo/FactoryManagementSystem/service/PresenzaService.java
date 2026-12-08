package com.demo.FactoryManagementSystem.service;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.repository.PresenzaRepository;

@Service
public class PresenzaService {
	
	private final PresenzaRepository repository;
	
	public PresenzaService(PresenzaRepository repository) {
		this.repository = repository;
	}
	
}
