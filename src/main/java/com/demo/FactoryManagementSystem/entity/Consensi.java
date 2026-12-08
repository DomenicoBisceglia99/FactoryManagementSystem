package com.demo.FactoryManagementSystem.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Consensi {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
	private long idConsenso;
    
    private String tipoModulo;
    
    private Boolean firmato;
    
    private LocalDate dataFirma;
    
    private LocalDate dataScadenza;
    
    @ManyToOne
    @JoinColumn(name = "id_tesseramento", nullable = false)
    private Tesseramento tesseramento;
    
    public Consensi() {
    	
    }

	public Consensi(String tipoModulo, Boolean firmato, LocalDate dataFirma, LocalDate dataScadenza, Tesseramento tesseramento) {
		super();
		this.tipoModulo = tipoModulo;
		this.firmato = firmato;
		this.dataFirma = dataFirma;
		this.dataScadenza = dataScadenza;
		this.tesseramento = tesseramento;
	}

	public long getIdConsenso() {
		return idConsenso;
	}

	public void setIdConsenso(long idConsenso) {
		this.idConsenso = idConsenso;
	}

	public String getTipoModulo() {
		return tipoModulo;
	}

	public void setTipoModulo(String tipoModulo) {
		this.tipoModulo = tipoModulo;
	}

	public Boolean getFirmato() {
		return firmato;
	}

	public void setFirmato(Boolean firmato) {
		this.firmato = firmato;
	}

	public LocalDate getDataFirma() {
		return dataFirma;
	}

	public void setDataFirma(LocalDate dataFirma) {
		this.dataFirma = dataFirma;
	}

	public LocalDate getDataScadenza() {
		return dataScadenza;
	}

	public void setDataScadenza(LocalDate dataScadenza) {
		this.dataScadenza = dataScadenza;
	}

	public Tesseramento getTesseramento() {
		return tesseramento;
	}

	public void setTesseramento(Tesseramento tesseramento) {
		this.tesseramento = tesseramento;
	}
    
    
	
}
