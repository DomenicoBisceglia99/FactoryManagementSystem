package com.demo.FactoryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.entity.Tesseramento;
import com.demo.FactoryManagementSystem.repository.TesseramentoRepository;

@Service
public class TesseramentoService {
	
	private final TesseramentoRepository repository;
	
	public TesseramentoService(TesseramentoRepository repository) {
		this.repository = repository;
	}
	
	public Tesseramento save(Tesseramento entity) {
		return repository.save(entity);
	}
	
	public Optional<Tesseramento> findById(Long id){
		return repository.findById(id);
	}
	
	public List<Tesseramento> findAll(){
		return repository.findAll();
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
	
}
