package com.demo.FactoryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.entity.Persona;
import com.demo.FactoryManagementSystem.repository.PersonaRepository;

@Service
public class PersonaService {
	
	private final PersonaRepository repository;
	
	public PersonaService(PersonaRepository repository) {
		this.repository = repository;
	}
	
	public Persona save(Persona entity) {
		return repository.save(entity);
	}
	
	public Optional<Persona> findById(Long id){
		return repository.findById(id);
	}
	
	public List<Persona> findAll(){
		return repository.findAll();
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
	
	public void findByCodiceFiscale(String codiceFiscale) {
		repository.findByCodiceFiscale(codiceFiscale);
	}
	
	public void findByCategoria(String categoria) {
		repository.findByCategoria(categoria);
	}
	
}
