package com.hibernate.manytomany;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
public class Emp {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
   private int e_id;
   private String e_name;
   
   @ManyToMany(cascade = CascadeType.ALL)
   @JoinTable
   (
		   name = "e_id_and_p_id",
           joinColumns = {@JoinColumn(name="employee_id")},
           inverseJoinColumns = {@JoinColumn(name="project_id")}
   )
   private List<Project>projects;

public Emp(int e_id, String e_name, List<Project> projects) {
	super();
	this.e_id = e_id;
	this.e_name = e_name;
	this.projects = projects;
}

public Emp() {
	super();
	// TODO Auto-generated constructor stub
}

public int getE_id() {
	return e_id;
}

public void setE_id(int e_id) {
	this.e_id = e_id;
}

public String getE_name() {
	return e_name;
}

public void setE_name(String e_name) {
	this.e_name = e_name;
}

public List<Project> getProjects() {
	return projects;
}

public void setProjects(List<Project> projects) {
	this.projects = projects;
}

@Override
public String toString() {
	return "Emp [e_id=" + e_id + ", e_name=" + e_name + ", projects=" + projects + "]";
}
   
   
}
