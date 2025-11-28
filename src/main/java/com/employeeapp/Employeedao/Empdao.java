package com.employeeapp.Employeedao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employeeapp.Entity.Employee;

@Repository
public class Empdao {

	@Autowired
	SessionFactory sf;

	public void addemployee(Employee emp) {
		Session s = sf.openSession();
		s.save(emp);
		Transaction t = s.beginTransaction();
		t.commit();

	}

	public void updateemployee(Employee emp) {
		Session s = sf.openSession();
		s.update(emp);
		Transaction t = s.beginTransaction();
		t.commit();

	}

	 public List<Employee> getallemployee() {
	        Session s = sf.openSession();
	        try {
	            Criteria c = s.createCriteria(Employee.class);
	            return c.list();
	        } finally {
	            s.close();  // IMPORTANT
	        }
	    }
	
	 public Employee getbyid(int id) {
			Session s = sf.openSession();
			return s.get(Employee.class, id);

		 
		 
		 
	 }
	 
	 public void deletebyid(int id) {
			Session s = sf.openSession();
			System.err.println(id);
			Employee e= s.get(Employee.class, id);
			s.delete(e);
			Transaction t = s.beginTransaction();
			t.commit();
		 
		 
		 
	 }
	 
	
	
	

}
