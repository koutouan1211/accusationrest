package com.lynda.accusationrest.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="utilisateur")
public class Utilisateur {
      @Id
      @GeneratedValue(strategy=GenerationType.IDENTITY)
	  Integer id;
	  String nom;
	  String prenom;
	  Integer contact;
	  String residence;
	  String motifplainte;
	  
	  public Utilisateur() {}
	  
	  public Integer getId() {
		  return id;
	  }
	  public void setId(Integer id) {
		  this.id = id;
	  }
	  public String getNom() {
		  return nom;
	  }
	  public void setNom(String nom) {
		  this.nom = nom;
	  }
	  public String getPrenom() {
		  return prenom;
	  }
	  public void setPrenom(String prenom) {
		  this.prenom = prenom;
	  }
	  public Integer getContact() {
		  return contact;
	  }
	  public void setContact(Integer contact) {
		  this.contact = contact;
	  }
	  public String getResidence() {
		  return residence;
	  }
	  public void setResidence(String residence) {
		  this.residence = residence;
	  }
	  public String getMotifplainte() {
		  return motifplainte;
	  }
	  public void setMotifplainte(String motifplainte) {
		  this.motifplainte = motifplainte;
	  }
	  
	  
}
