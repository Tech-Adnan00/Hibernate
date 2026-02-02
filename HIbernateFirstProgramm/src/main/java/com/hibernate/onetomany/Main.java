package com.hibernate.onetomany;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("com/hibernate/onetomany/hibernate-cfg.xml");

		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();

		Transaction transaction = session.beginTransaction();

		Department department = new Department();
		department.setDep_name("IT Department ");
		department.setDep_address("Mumbai");
		;

		Employee employee1 = new Employee();
		employee1.setEmp_name("Moiez");
		employee1.setEmp_salary(1242.442);
		employee1.setDepartment(department);

		Employee employee2 = new Employee();
		employee2.setEmp_name("Amir");
		employee2.setEmp_salary(873449.834);
		employee2.setDepartment(department);

		Employee employee3 = new Employee();
		employee3.setEmp_name("dilshad");
		employee3.setEmp_salary(2873.8304);
		employee3.setDepartment(department);

		ArrayList<Employee> emp = new ArrayList<Employee>();
		emp.add(employee1);
		emp.add(employee2);
		emp.add(employee3);
		department.setEmployee(emp);
		session.save(department);

		
		  Department depa = session.get(Department.class, 1);
		  System.out.println(depa.getEmployee());
		 
			/*
			 * Employee employee = session.get(Employee.class, 1);
			 * System.out.println(employee);
			 */

		/*
		 * for (Employee e : depa.getEmployee()) { System.out.println("Employee: " +
		 * e.getEmp_name() + ", Salary: " + e.getEmp_salary()); }
		 */
		transaction.commit();
		factory.close();
		session.close();
		System.out.println("Successful");

	}
}
