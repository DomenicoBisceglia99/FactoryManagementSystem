package com.demo.FactoryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.entity.Consensi;
import com.demo.FactoryManagementSystem.repository.ConsensiRepository;

@Service
public class ConsensiService {

	private final ConsensiRepository repository;
	
	public ConsensiService(ConsensiRepository repository) {
		this.repository = repository;
	}
	
	public Consensi save(Consensi entity) {
		return repository.save(entity);
	}
	
	public Optional<Consensi> findById(Long id){
		return repository.findById(id);
	}
	
	public List<Consensi> findAll(){
		return repository.findAll();
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
	
}
