package com.demo.FactoryManagementSystem.entity;

import java.util.List;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Persona {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
	private long idPersona;
	
    @Column(nullable = false)
	private String nome;
	
    @Column(nullable = false)
	private String cognome;
	
    @Column(nullable = false)
	private Date dataNascita;
	
    @Column(nullable = false, unique  =true)
	private String codiceFiscale;
	
    @Column(nullable = false)
	private String categoria; 
	
    @OneToOne(mappedBy = "persona")
    private Contatti contatto;
    
    @OneToOne(mappedBy = "persona")
    private Accesso accesso;
    
    @OneToMany(mappedBy="persona")
    private List<Tesseramento> tesseramento;
    
    @OneToMany(mappedBy="persona")
    private List<Consensi> consenso;
    
    @OneToMany(mappedBy="minore")
    private List<Tutela> minore;
    
    @OneToMany(mappedBy="tutore")
    private List<Tutela> tutore;

	public long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(long idPersona) {
		this.idPersona = idPersona;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public Date getDataNascita() {
		return dataNascita;
	}

	public void setDataNascita(Date dataNascita) {
		this.dataNascita = dataNascita;
	}

	public String getCodiceFiscale() {
		return codiceFiscale;
	}

	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public Contatti getContatto() {
		return contatto;
	}

	public void setContatto(Contatti contatto) {
		this.contatto = contatto;
	}

	public Accesso getAccesso() {
		return accesso;
	}

	public void setAccesso(Accesso accesso) {
		this.accesso = accesso;
	}

	public List<Tesseramento> getTesseramento() {
		return tesseramento;
	}

	public void setTesseramento(List<Tesseramento> tesseramento) {
		this.tesseramento = tesseramento;
	}

	public List<Consensi> getConsenso() {
		return consenso;
	}

	public void setConsenso(List<Consensi> consenso) {
		this.consenso = consenso;
	}

	public List<Tutela> getMinore() {
		return minore;
	}

	public void setMinore(List<Tutela> minore) {
		this.minore = minore;
	}

	public List<Tutela> getTutore() {
		return tutore;
	}

	public void setTutore(List<Tutela> tutore) {
		this.tutore = tutore;
	}
    
    public Persona() {
    	
    }

	public Persona(String nome, String cognome, Date dataNascita, String codiceFiscale, String categoria,
			Contatti contatto, Accesso accesso, List<Tesseramento> tesseramento, List<Consensi> consenso,
			List<Tutela> minore, List<Tutela> tutore) {
		super();
		this.nome = nome;
		this.cognome = cognome;
		this.dataNascita = dataNascita;
		this.codiceFiscale = codiceFiscale;
		this.categoria = categoria;
		this.contatto = contatto;
		this.accesso = accesso;
		this.tesseramento = tesseramento;
		this.consenso = consenso;
		this.minore = minore;
		this.tutore = tutore;
	}
    
    
    
}
