package com.demo.FactoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.FactoryManagementSystem.entity.Presenza;
import org.springframework.stereotype.Repository;
@Repository
public interface PresenzaRepository extends JpaRepository<Presenza, Long>{

}
