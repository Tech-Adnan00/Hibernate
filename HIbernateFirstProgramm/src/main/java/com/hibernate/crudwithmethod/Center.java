package com.hibernate.crudwithmethod;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Center {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cnt_id;
	private String cnt_name;
	private String cnt_address;
	
	public int getCnt_id() {
		return cnt_id;
	}
	public void setCnt_id(int cnt_id) {
		this.cnt_id = cnt_id;
	}
	public String getCnt_name() {
		return cnt_name;
	}
	public void setCnt_name(String cnt_name) {
		this.cnt_name = cnt_name;
	}
	public String getCnt_address() {
		return cnt_address;
	}
	public void setCnt_address(String cnt_address) {
		this.cnt_address = cnt_address;
	}
	@Override
	public String toString() {
		return "Center [cnt_id=" + cnt_id + ", cnt_name=" + cnt_name + ", cnt_address=" + cnt_address + "]";
	}
	
	

  
}
