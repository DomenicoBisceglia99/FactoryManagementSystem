package com.demo.FactoryManagementSystem.entity;

import java.util.Date;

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
    
    private Date dataFirma;
    
    private Date dataScadenza;
    
    @ManyToOne
    @JoinColumn(name = "id_persona", nullable = false)
    private Persona persona;
    
    public Consensi() {
    	
    }

	public Consensi(String tipoModulo, Boolean firmato, Date dataFirma, Date dataScadenza, Persona persona) {
		super();
		this.tipoModulo = tipoModulo;
		this.firmato = firmato;
		this.dataFirma = dataFirma;
		this.dataScadenza = dataScadenza;
		this.persona = persona;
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

	public Date getDataFirma() {
		return dataFirma;
	}

	public void setDataFirma(Date dataFirma) {
		this.dataFirma = dataFirma;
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
    
    
	
}
