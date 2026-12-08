package com.demo.FactoryManagementSystem.service;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.repository.ConsensiRepository;

@Service
public class ConsensiService {

	private final ConsensiRepository repository;
	
	public ConsensiService(ConsensiRepository repository) {
		this.repository = repository;
	}
	
}
