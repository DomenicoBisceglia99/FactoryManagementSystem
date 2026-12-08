package com.demo.FactoryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.FactoryManagementSystem.entity.Accesso;

import org.springframework.stereotype.Repository;
@Repository
public interface AccessoRepository extends JpaRepository<Accesso, Long> {

}
