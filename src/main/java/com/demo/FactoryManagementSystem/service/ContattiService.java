package com.demo.FactoryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.entity.Contatti;
import com.demo.FactoryManagementSystem.repository.ContattiRepository;

@Service
public class ContattiService {
	private final ContattiRepository repository;
	
	public ContattiService(ContattiRepository repository) {
		this.repository = repository;
	}
	
	public Contatti save(Contatti entity) {
		return repository.save(entity);
	}
	
	public Optional<Contatti> findById(Long id){
		return repository.findById(id);
	}
	
	public List<Contatti> findAll(){
		return repository.findAll();
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
	
}
