package com.demo.FactoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.FactoryManagementSystem.entity.Tutela;
import org.springframework.stereotype.Repository;
@Repository
public interface TutelaRepository extends JpaRepository<Tutela, Long>{

}
