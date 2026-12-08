package com.demo.FactoryManagementSystem.service;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.repository.AccessoRepository;

@Service
public class AccessoService {
	
	private final AccessoRepository repository;
	
	public AccessoService(AccessoRepository repository) {
		this.repository = repository;
	}
	
}
