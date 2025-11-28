package com.employeeapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.employeeapp.Entity.Employee;
import com.employeeapp.Service.Empservice;

@Controller
public class Empcontroller {
	@Autowired
	Empservice es;

	@GetMapping("/viewall")
	public String viewdata(Model model) {

		model.addAttribute("allemp", es.getallemployee());

		return "viewemployee";
	}
	
	
	@GetMapping("/login")
	public String login() {


		return "login";
	}
	
	@PostMapping("/logincheck")
	public String checklogin(@RequestParam String email,
	                         @RequestParam String password,
	                         Model model,RedirectAttributes ra) {

	    List<Employee> ls = es.getallemployee();

	    boolean found = false;

	    for (Employee emp : ls) {
	        if(emp.getEmail().equals(email) && emp.getPassword().equals(password)) {
	            found = true;
	            break;
	        }
	    }

	    if(found){
	        
               ra.addFlashAttribute("sucess", "Login Sucessfully");
	    	return "redirect:/viewall";
	    } else {
	        model.addAttribute("error", "Invalid email or password!");
	        return "login";
	    }
	}
	
	

	@GetMapping("/form")
	public String viewform(Model model) {
		model.addAttribute("allemp", es.getallemployee());

		return "empform";
	}

	@PostMapping("/save")
	public String addemployee(@RequestParam("eid") String eid, @RequestParam("firstname") String firstname,
			@RequestParam("lastname") String lastname, @RequestParam("email") String email,
			@RequestParam("password") String password, @RequestParam("state") String state,
			@RequestParam("city") String city, RedirectAttributes redirectAttributes) {

		Employee emp = new Employee();
		emp.setEid(eid);
		emp.setFirstname(firstname);
		emp.setLastname(lastname);
		emp.setEmail(email);
		emp.setPassword(password);
		emp.setState(state);
		emp.setCity(city);

		es.addemployee(emp);
		
	    redirectAttributes.addFlashAttribute("msg2", "Data Added successfully!");


		return "redirect:/viewall";
	}

	@GetMapping("/allemp")
	public List<Employee> getallemployee() {

		return es.getallemployee();
	}

	@GetMapping("/update/{id}")
	public String fillupdate(@PathVariable int id, Model model) {

		Employee e = es.getbyid(id);

		model.addAttribute("empl", e);

		return "updateform";

	}

	@PostMapping("/update")
	public String updateemployee(
	        @RequestParam("id") int id,
	        @RequestParam("eid") String eid,
	        @RequestParam("firstname") String firstname,
	        @RequestParam("lastname") String lastname,
	        @RequestParam("email") String email,
	        @RequestParam("password") String password,
	        @RequestParam("state") String state,
	        @RequestParam("city") String city,  RedirectAttributes redirectAttributes) {

	    // VERY IMPORTANT: fetch existing data
	    Employee emp = es.getbyid(id);

	    // Update fields
	    emp.setEid(eid);
	    emp.setFirstname(firstname);
	    emp.setLastname(lastname);
	    emp.setEmail(email);
	    emp.setPassword(password);
	    emp.setState(state);
	    emp.setCity(city);

	    // Save updated object
	    es.updateemployee(emp);
	    redirectAttributes.addFlashAttribute("msg", "Data updated successfully!");

	    return "redirect:/viewall";
	}

	@GetMapping("/delete/{id}")
	public String deletebyid(@PathVariable int id) {

		es.deletebyid(id);
		return "redirect:/viewall";
	}
	
	

}
