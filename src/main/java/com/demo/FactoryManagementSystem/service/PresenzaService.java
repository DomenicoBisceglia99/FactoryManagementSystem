package com.demo.FactoryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.entity.Presenza;
import com.demo.FactoryManagementSystem.repository.PresenzaRepository;

@Service
public class PresenzaService {
	
	private final PresenzaRepository repository;
	
	public PresenzaService(PresenzaRepository repository) {
		this.repository = repository;
	}
	
	public Presenza save(Presenza entity) {
		return repository.save(entity);
	}
	
	public Optional<Presenza> findById(Long id){
		return repository.findById(id);
	}
	
	public List<Presenza> findAll(){
		return repository.findAll();
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
	
}
