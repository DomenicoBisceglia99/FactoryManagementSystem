package com.demo.FactoryManagementSystem.service;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.repository.TutelaRepository;

@Service
public class TutelaService {
	
	private final TutelaRepository repository;
	
	public TutelaService(TutelaRepository repository) {
		this.repository = repository;
	}
	
}
