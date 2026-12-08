package com.demo.FactoryManagementSystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Contatti {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
	private long idContatto;
    
    @Column(nullable = false)
    private String email;
    
    @Column(nullable = false)
    private String telefono;
    
    @Column(nullable = false)
    private String indirizzo;
    
    @OneToOne
    @JoinColumn(name = "id_persona", nullable=false)
    private Persona persona;

	public long getIdContatto() {
		return idContatto;
	}

	public void setIdContatto(long idContatto) {
		this.idContatto = idContatto;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getIndirizzo() {
		return indirizzo;
	}

	public void setIndirizzo(String indirizzo) {
		this.indirizzo = indirizzo;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}
	
    
    public Contatti() {
    	
    }

	public Contatti(String email, String telefono, String indirizzo, Persona persona) {
		super();
		this.email = email;
		this.telefono = telefono;
		this.indirizzo = indirizzo;
		this.persona = persona;
	}
    
    
    
}
