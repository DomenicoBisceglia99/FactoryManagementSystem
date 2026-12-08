package com.demo.FactoryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.entity.Accesso;
import com.demo.FactoryManagementSystem.repository.AccessoRepository;

@Service
public class AccessoService {
	
	private final AccessoRepository repository;
	
	public AccessoService(AccessoRepository repository) {
		this.repository = repository;
	}
	
	public Accesso save(Accesso entity) {
		return repository.save(entity);
	}
	
	public Optional<Accesso> findById(Long id){
		return repository.findById(id);
	}
	
	public List<Accesso> findAll(){
		return repository.findAll();
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
	
}
