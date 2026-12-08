package com.demo.FactoryManagementSystem.service;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.repository.ContattiRepository;

@Service
public class ContattiService {
	private final ContattiRepository repository;
	
	public ContattiService(ContattiRepository repository) {
		this.repository = repository;
	}
}
