package com.hibernate.onetoonebydirectional;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity(name = "passport_details")
public class Passport {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int ps_id;
	private String ps_valid;
	private String ps_type;
	@OneToOne(mappedBy = "passport")
	private Person person;

	public Passport(int ps_id, String ps_valid, String ps_type, Person person) {
		super();
		this.ps_id = ps_id;
		this.ps_valid = ps_valid;
		this.ps_type = ps_type;
		this.person = person;
	}

	public Passport() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getPs_id() {
		return ps_id;
	}

	public void setPs_id(int ps_id) {
		this.ps_id = ps_id;
	}

	public String getPs_valid() {
		return ps_valid;
	}

	public void setPs_valid(String ps_valid) {
		this.ps_valid = ps_valid;
	}

	public String getPs_type() {
		return ps_type;
	}

	public void setPs_type(String ps_type) {
		this.ps_type = ps_type;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	@Override
	public String toString() {
		return "Passport [ps_id=" + ps_id + ", ps_valid=" + ps_valid + ", ps_type=" + ps_type +  "]";
	}

}
