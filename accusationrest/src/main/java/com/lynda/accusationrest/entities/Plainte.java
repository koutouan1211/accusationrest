package com.lynda.accusationrest.entities;



import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="plainte")
public class Plainte {
	      @Id
	      @GeneratedValue(strategy=GenerationType.IDENTITY)
          Integer id;
          Date dateplainte;
          Integer idu;
		  public Integer getId() {
			  return id;
		  }
		  public void setId(Integer id) {
			  this.id = id;
		  }
		  public Date getDateplainte() {
			  return dateplainte;
		  }
		  public void setDateplainte(Date dateplainte) {
			  this.dateplainte = dateplainte;
		  }
		  public Integer getIdu() {
			  return idu;
		  }
		  
		  public void setIdu(Integer idu) {
			  this.idu = idu;
		  }
          
          
}


