package com.demo.FactoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.FactoryManagementSystem.entity.Consensi;
import org.springframework.stereotype.Repository;
@Repository
public interface ConsensiRepository extends JpaRepository<Consensi, Long> {

}
