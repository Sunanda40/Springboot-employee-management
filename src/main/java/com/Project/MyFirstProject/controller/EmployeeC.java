package com.Project.MyFirstProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Project.MyFirstProject.model.EmployeeM;
import com.Project.MyFirstProject.repo.EmployeeRepository;

@RestController
@RequestMapping("/api/v")
public class EmployeeC {
	@Autowired
	EmployeeRepository employeeRepo;

	@PostMapping("/insert")
	EmployeeM insertEmployeeM(@RequestBody EmployeeM e) {
		EmployeeM e1 = null;
		return employeeRepo.save(e);

	}

	@GetMapping("/getAll")
	public List<EmployeeM> getEmployees() {
		// List<EmployeeM> Emplist=null;
		return employeeRepo.findAll();
	}

	@GetMapping("/get/{id}")
	public EmployeeM getEmployeeById(@PathVariable int id) {
		return employeeRepo.findById(id).orElse(null);

	}

	@PutMapping("/update/{id}")
	public EmployeeM updateEmployee(@PathVariable int id, @RequestBody EmployeeM employee) {
		EmployeeM existingEmployee = employeeRepo.findById(id).orElse(null);
		if (existingEmployee != null) {
			existingEmployee.setName(employee.getName());
			existingEmployee.setSal(employee.getSal());
			existingEmployee.setDesig(employee.getDesig());
			return employeeRepo.save(existingEmployee);
		}
		return null;
	}

	@DeleteMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable int id) {
		employeeRepo.deleteById(id);
		return "Employee deleted by id:" + id;
	}
}
