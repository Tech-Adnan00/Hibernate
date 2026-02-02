package com.hibernate.manytomany;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Project {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int p_id;
private String p_name;

@ManyToMany(mappedBy = "projects")
private List<Emp> emps;

public Project(int p_id, String p_name, List<Emp> emps) {
	super();
	this.p_id = p_id;
	this.p_name = p_name;
	this.emps = emps;
}

public Project() {
	super();
	// TODO Auto-generated constructor stub
}

public int getP_id() {
	return p_id;
}

public void setP_id(int p_id) {
	this.p_id = p_id;
}

public String getP_name() {
	return p_name;
}

public void setP_name(String p_name) {
	this.p_name = p_name;
}

public List<Emp> getEmps() {
	return emps;
}

public void setEmps(List<Emp> emps) {
	this.emps = emps;
}

@Override
public String toString() {
	return "Project [p_id=" + p_id + ", p_name=" + p_name + ", emps=" + emps + "]";
}



}
