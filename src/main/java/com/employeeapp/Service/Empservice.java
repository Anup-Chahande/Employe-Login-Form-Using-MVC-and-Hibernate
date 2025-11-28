package com.employeeapp.Service;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employeeapp.Employeedao.Empdao;
import com.employeeapp.Entity.Employee;

@Service
public class Empservice {

	@Autowired
	Empdao d;

	public void addemployee(Employee emp) {

		d.addemployee(emp);

	}

	public void updateemployee(Employee emp) {

		d.updateemployee(emp);

	}
	
	public List<Employee> getallemployee() {
             

		return d.getallemployee();
	}
	
	 public Employee getbyid(int id) {
			return d.getbyid(id);

	 }
	 public void deletebyid(int id) {
			
			d.deletebyid(id);
		 
		 
		 
	 }
	 

}
