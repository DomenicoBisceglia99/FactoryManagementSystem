package com.demo.FactoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.FactoryManagementSystem.entity.Tesseramento;
import org.springframework.stereotype.Repository;
@Repository
public interface TesseramentoRepository extends JpaRepository<Tesseramento, Long>{

}
