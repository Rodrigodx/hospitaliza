package services;

import java.util.Optional;

import enums.EmployeeRole;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import models.Employee;
import repositories.EmployeeRepository;

@ApplicationScoped
public class EmployeeSyncService {

    @Inject
    private EmployeeRepository employeeRepository;

    @Transactional
    public Employee syncEmployee(String sub, String name, String email, EmployeeRole role) {
        
    	if (sub == null || sub.isBlank()) {
            throw new IllegalArgumentException("Claim 'sub' do token OIDC é obrigatória.");
        }
        if (role == null) {
            throw new IllegalArgumentException("O usuário precisa possuir uma role válida do Hospitaliza.");
        }

        String resolvedEmail = (email != null && !email.isBlank()) ? email.trim() : null;
    	
    	Optional<Employee> existing = employeeRepository.findBySub(sub);

        if (existing.isPresent()) {
            Employee employee = existing.get();
            employee.setName(name);
            employee.setEmail(email);
            employee.setRole(role);
            return employee;
        }

        Employee newEmployee = new Employee();
        newEmployee.setSub(sub);
        newEmployee.setName(name);
        newEmployee.setEmail(email);
        newEmployee.setRole(role);
        newEmployee.setActive(true);

        employeeRepository.save(newEmployee);
        return newEmployee;
    }
}