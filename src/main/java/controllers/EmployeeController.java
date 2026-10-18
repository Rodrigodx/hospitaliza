package controllers;

import java.io.Serializable;

import enums.EmployeeRole;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import models.Employee;
import services.EmployeeService;

@Named
@ViewScoped
public class EmployeeController implements Serializable {


	private static final long serialVersionUID = 1L;

	private Employee employee;
	
	@Inject
	private EmployeeService service;
	
	public EmployeeRole[] getRoles() {
        return EmployeeRole.values();
    }
	
	@PostConstruct
	public void init() {
		this.employee = new Employee();
	}
	
	public void save() {
		service.save(employee);
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
}

