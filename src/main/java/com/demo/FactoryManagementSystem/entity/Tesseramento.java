package com.demo.FactoryManagementSystem.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Tesseramento {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private long idTesseramento;
    
    @Column(nullable = false)
    private LocalDate dataTesseramento;
    
    @Column(nullable = false)
    private LocalDate dataScadenza;
	
    @ManyToOne
    @JoinColumn(name = "id_persona", nullable = false)
    private Persona persona;
    
    @OneToMany(mappedBy="tesseramento")
    private List<Presenza> presenza;
    
    @OneToMany(mappedBy="tesseramento")
    private List<Consensi> consenso;
    
    public Tesseramento() {
    	
    }

	public long getIdTesseramento() {
		return idTesseramento;
	}

	public List<Presenza> getPresenza() {
		return presenza;
	}

	public void setPresenza(List<Presenza> presenza) {
		this.presenza = presenza;
	}

	public List<Consensi> getConsenso() {
		return consenso;
	}

	public void setConsenso(List<Consensi> consenso) {
		this.consenso = consenso;
	}

	public void setIdTesseramento(long idTesseramento) {
		this.idTesseramento = idTesseramento;
	}

	public LocalDate getDataTesseramento() {
		return dataTesseramento;
	}

	public void setDataTesseramento(LocalDate dataTesseramento) {
		this.dataTesseramento = dataTesseramento;
	}

	public LocalDate getDataScadenza() {
		return dataScadenza;
	}

	public void setDataScadenza(LocalDate dataScadenza) {
		this.dataScadenza = dataScadenza;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}

	public Tesseramento(LocalDate dataTesseramento, LocalDate dataScadenza, Persona persona, List<Consensi> consenso) {
		super();
		this.dataTesseramento = dataTesseramento;
		this.dataScadenza = dataScadenza;
		this.persona = persona;
		this.consenso = consenso;
	}
    
    
    
    
}
