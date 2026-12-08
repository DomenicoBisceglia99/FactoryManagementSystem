package com.demo.FactoryManagementSystem.entity;

import java.util.Date;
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
    private Date dataTesseramento;
    
    @Column(nullable = false)
    private Date dataScadenza;
	
    @ManyToOne
    @JoinColumn(name = "id_persona", nullable = false)
    private Persona persona;
    
    @OneToMany(mappedBy="tessera")
    private List<Presenza> presenza;
    
    public Tesseramento() {
    	
    }

	public long getIdTesseramento() {
		return idTesseramento;
	}

	public void setIdTesseramento(long idTesseramento) {
		this.idTesseramento = idTesseramento;
	}

	public Date getDataTesseramento() {
		return dataTesseramento;
	}

	public void setDataTesseramento(Date dataTesseramento) {
		this.dataTesseramento = dataTesseramento;
	}

	public Date getDataScadenza() {
		return dataScadenza;
	}

	public void setDataScadenza(Date dataScadenza) {
		this.dataScadenza = dataScadenza;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}

	public Tesseramento(Date dataTesseramento, Date dataScadenza, Persona persona) {
		super();
		this.dataTesseramento = dataTesseramento;
		this.dataScadenza = dataScadenza;
		this.persona = persona;
	}
    
    
    
    
}
