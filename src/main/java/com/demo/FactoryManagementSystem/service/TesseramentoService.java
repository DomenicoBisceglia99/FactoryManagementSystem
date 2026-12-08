package com.demo.FactoryManagementSystem.service;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.repository.TesseramentoRepository;

@Service
public class TesseramentoService {
	
	private final TesseramentoRepository repository;
	
	public TesseramentoService(TesseramentoRepository repository) {
		this.repository = repository;
	}
	
}
