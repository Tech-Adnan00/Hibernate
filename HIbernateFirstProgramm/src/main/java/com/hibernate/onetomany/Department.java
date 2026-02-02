package com.hibernate.onetomany;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Department {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int dep_id;
	private String dep_name;
	private String dep_address;
	@OneToMany( mappedBy = "department",cascade = CascadeType.ALL)
	private List<Employee> employee;

	public Department(int dep_id, String dep_name, String dep_address, List<Employee> employee) {
		super();
		this.dep_id = dep_id;
		this.dep_name = dep_name;
		this.dep_address = dep_address;
		this.employee = employee;
	}

	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getDep_id() {
		return dep_id;
	}

	public void setDep_id(int dep_id) {
		this.dep_id = dep_id;
	}

	public String getDep_name() {
		return dep_name;
	}

	public void setDep_name(String dep_name) {
		this.dep_name = dep_name;
	}

	public String getDep_address() {
		return dep_address;
	}

	public void setDep_address(String dep_address) {
		this.dep_address = dep_address;
	}

	public List<Employee> getEmployee() {
		return employee;
	}

	public void setEmployee(List<Employee> employee) {
		this.employee = employee;
	}

	@Override
	public String toString() {
		return "Departmennt [dep_id=" + dep_id + ", dep_name=" + dep_name + ", dep_address=" + dep_address
				+ "]";
	}

}
