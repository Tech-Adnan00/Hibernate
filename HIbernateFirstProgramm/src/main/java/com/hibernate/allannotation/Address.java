package com.hibernate.allannotation;



import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity
@Table(name = "student_address")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
	private int addressId;
    
    @Column(length = 50, name = "street_area")
	private String street ;
    
    @Column(length = 50,name = "city_area")
    private String city;
    
    @Column(name = "is_open")
	private boolean isopen;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date;
	
	@Transient
	private double x;
	
	public Address(int addressId, String street, boolean isopen, Date date, double x) {
		super();
		this.addressId = addressId;
		this.street = street;
		this.isopen = isopen;
		this.date = date;
		this.x = x;
	}
	
	

	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}



	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public boolean isIsopen() {
		return isopen;
	}
	
	

	public String getCity() {
		return city;
	}



	public void setCity(String city) {
		this.city = city;
	}



	public void setIsopen(boolean isopen) {
		this.isopen = isopen;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public double getX() {
		return x;
	}

	public void setX(double x) {
		this.x = x;
	}

	@Override
	public String toString() {
		return "Address [addressId=" + addressId + ", street=" + street + ", isopen=" + isopen + ", date=" + date
				+ ", x=" + x + "]";
	}
	
	
	
	
}
