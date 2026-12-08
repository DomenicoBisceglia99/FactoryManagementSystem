package com.demo.FactoryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.demo.FactoryManagementSystem.entity.Tutela;
import com.demo.FactoryManagementSystem.repository.TutelaRepository;

@Service
public class TutelaService {
	
	private final TutelaRepository repository;
	
	public TutelaService(TutelaRepository repository) {
		this.repository = repository;
	}
	
	public Tutela save(Tutela entity) {
		return repository.save(entity);
	}
	
	public Optional<Tutela> findById(Long id){
		return repository.findById(id);
	}
	
	public List<Tutela> findAll(){
		return repository.findAll();
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
	
}
