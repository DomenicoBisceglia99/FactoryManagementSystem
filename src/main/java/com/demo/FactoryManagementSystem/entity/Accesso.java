package com.demo.FactoryManagementSystem.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Accesso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
	private long idAccesso;
    
    @Column(nullable = false, unique=true)
    private String username;
    
    @Column(nullable = false)
    private String passwordHash;
    
    @Column(nullable = false)
    private Boolean attivo;
    
    @OneToOne
    @JoinColumn(name="id_persona", nullable = false)
    private Persona persona;

	public long getIdAccesso() {
		return idAccesso;
	}

	public void setIdAccesso(long idAccesso) {
		this.idAccesso = idAccesso;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}
	
    public Accesso() {
    	
    }

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public Boolean getAttivo() {
		return attivo;
	}

	public void setAttivo(Boolean attivo) {
		this.attivo = attivo;
	}

	public Accesso(String username, String passwordHash, Boolean attivo, Persona persona) {
		super();
		this.username = username;
		this.passwordHash = passwordHash;
		this.attivo = attivo;
		this.persona = persona;
	}

    
    
    
    
}
