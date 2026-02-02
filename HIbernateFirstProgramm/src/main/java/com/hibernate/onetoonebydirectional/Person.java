package com.hibernate.onetoonebydirectional;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity(name = "person_details")

public class Person {
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private int person_id;
	private String person_name;
	private String person_address;
	@OneToOne(cascade = CascadeType.ALL)
	private Passport passport;
	
	
	public Person(int person_id, String person_name, String person_address, Passport passport) {
		super();
		this.person_id = person_id;
		this.person_name = person_name;
		this.person_address = person_address;
		this.passport = passport;
	}


	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}


	public int getPerson_id() {
		return person_id;
	}


	public void setPerson_id(int person_id) {
		this.person_id = person_id;
	}


	public String getPerson_name() {
		return person_name;
	}


	public void setPerson_name(String person_name) {
		this.person_name = person_name;
	}


	public String getPerson_address() {
		return person_address;
	}


	public void setPerson_address(String person_address) {
		this.person_address = person_address;
	}


	public Passport getPassport() {
		return passport;
	}


	public void setPassport(Passport passport) {
		this.passport = passport;
	}


	@Override
	public String toString() {
		return "Person [person_id=" + person_id + ", person_name=" + person_name + ", person_address=" + person_address
				+ "]";
	}


	
	
 

	
	
	
	

}
