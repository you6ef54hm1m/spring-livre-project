package com.etudiant.Livre.entities;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Livre {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long idLivre;
	private String TitreLivre;
	private double prixLivre;
	private Date dateCreation;
	
	
	
	
	
	public Livre() {
		super();
		
		
		
	}
	public Livre(String titreLivre, double prixLivre, Date dateCreation) {
		super();
		TitreLivre = titreLivre;
		this.prixLivre = prixLivre;
		this.dateCreation = dateCreation;
	}
	
	
	
	public Long getIdLivre() {
		return idLivre;
	}
	public void setIdLivre(Long idLivre) {
		this.idLivre = idLivre;
	}
	public String getTitreLivre() {
		return TitreLivre;
	}
	public void setTitreLivre(String titreLivre) {
		TitreLivre = titreLivre;
	}
	public double getPrixLivre() {
		return prixLivre;
	}
	public void setPrixLivre(double prixLivre) {
		this.prixLivre = prixLivre;
	}
	public Date getDateCreation() {
		return dateCreation;
	}
	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}
	
	
	@Override
	public String toString() {
		return "Livre [idLivre=" + idLivre + ", TitreLivre=" + TitreLivre + ", prixLivre=" + prixLivre
				+ ", dateCreation=" + dateCreation + "]";
	}
	
	
	
	
	
}
