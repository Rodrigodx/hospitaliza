package services;

import java.util.List;

import enums.EmployeeRole;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import models.Employee;
import repositories.EmployeeRepository;

@ApplicationScoped
public class EmployeeService {
	
	@Inject
	private EmployeeRepository repository;
	
	@Transactional
	public Employee save (Employee emp) {
				
		return repository.save(emp);
	}
	
	public List<Employee> findAll() {
		return repository.findAll();
	}
}
