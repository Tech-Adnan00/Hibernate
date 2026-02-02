package com.hibernate.embeddable;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;



@Entity
public class Studentsss{
	
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
 private String name ;
 private Certificate certi;


public Studentsss(int id, String name, Certificate certi) {
	super();
	this.id = id;
	this.name = name;
	this.certi = certi;
}


public Studentsss() {
	super();
	// TODO Auto-generated constructor stub
}


public int getId() {
	return id;
}


public void setId(int id) {
	this.id = id;
}


public String getName() {
	return name;
}


public void setName(String name) {
	this.name = name;
}




public Certificate getCerti() {
	return certi;
}


public void setCerti(Certificate certi) {
	this.certi = certi;
}


@Override
public String toString() {
	return "Studentsss [id=" + id + ", name=" + name + ", certi=" + certi + "]";
}


}
