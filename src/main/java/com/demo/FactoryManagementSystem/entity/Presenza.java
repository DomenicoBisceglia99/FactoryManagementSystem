package com.demo.FactoryManagementSystem.entity;

import java.time.LocalTime;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Presenza {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
	private long idPresenza;
    
    @Column(nullable = false)
    private LocalDate dataPresenza;
    
    @Column(nullable = false)
    private LocalTime oraIngresso;
    
    @Column(nullable = false)
    private LocalTime oraUscita;
    
    @ManyToOne
    @JoinColumn(name = "id_tesseramento", nullable = false)
    private Tesseramento tesseramento;
	
    @ManyToOne
    @JoinColumn(name = "registrata_da", nullable = false)
    private Accesso registrataDa;
    
    public Presenza() {
    	
    }

	public long getIdPresenza() {
		return idPresenza;
	}

	public void setIdPresenza(long idPresenza) {
		this.idPresenza = idPresenza;
	}

	public LocalDate getDataPresenza() {
		return dataPresenza;
	}

	public void setDataPresenza(LocalDate dataPresenza) {
		this.dataPresenza = dataPresenza;
	}

	public LocalTime getOraIngresso() {
		return oraIngresso;
	}

	public void setOraIngresso(LocalTime oraIngresso) {
		this.oraIngresso = oraIngresso;
	}

	public LocalTime getOraUscita() {
		return oraUscita;
	}

	public void setOraUscita(LocalTime oraUscita) {
		this.oraUscita = oraUscita;
	}

	public Tesseramento getTesseramento() {
		return tesseramento;
	}

	public void setTesseramento(Tesseramento tesseramento) {
		this.tesseramento = tesseramento;
	}

	public Accesso getRegistrataDa() {
		return registrataDa;
	}

	public void setRegistrataDa(Accesso registrataDa) {
		this.registrataDa = registrataDa;
	}

	public Presenza(LocalDate dataPresenza, LocalTime oraIngresso, LocalTime oraUscita, Tesseramento tesseramento,
			Accesso registrataDa) {
		super();
		this.dataPresenza = dataPresenza;
		this.oraIngresso = oraIngresso;
		this.oraUscita = oraUscita;
		this.tesseramento = tesseramento;
		this.registrataDa = registrataDa;
	}
    
    
    
}
