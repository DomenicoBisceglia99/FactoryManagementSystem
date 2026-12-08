package com.demo.FactoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.FactoryManagementSystem.entity.Contatti;
import org.springframework.stereotype.Repository;
@Repository
public interface ContattiRepository extends JpaRepository<Contatti, Long>{

}
