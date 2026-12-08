package com.demo.FactoryManagementSystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Tutela {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
	private long idTutela;
    
    @ManyToOne
    @JoinColumn(name = "id_minore", nullable = false)
    private Persona minore;
    
    @ManyToOne
    @JoinColumn(name = "id_tutore", nullable = false)
    private Persona tutore;
    
    private String rapporto;
    
    public Tutela() {
    	
    }

	public long getIdTutela() {
		return idTutela;
	}

	public void setIdTutela(long idTutela) {
		this.idTutela = idTutela;
	}

	public Persona getMinore() {
		return minore;
	}

	public void setMinore(Persona minore) {
		this.minore = minore;
	}

	public Persona getTutore() {
		return tutore;
	}

	public void setTutore(Persona tutore) {
		this.tutore = tutore;
	}

	public String getRapporto() {
		return rapporto;
	}

	public void setRapporto(String rapporto) {
		this.rapporto = rapporto;
	}

	public Tutela(Persona minore, Persona tutore, String rapporto) {
		super();
		this.minore = minore;
		this.tutore = tutore;
		this.rapporto = rapporto;
	}
    
    
	
}
