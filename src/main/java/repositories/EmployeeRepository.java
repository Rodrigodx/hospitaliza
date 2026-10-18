package repositories;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import models.Employee;

@ApplicationScoped
public class EmployeeRepository {

	@PersistenceContext(unitName = "HospitalizaDS")
	private EntityManager em;

	public Employee save (Employee emp) {
		
		if (emp.getId() != null) {
			em.persist(emp);
			return emp;
		} else {
			return em.merge(emp);
		}
	}
	
	public List<Employee> findAll (){
		return em.createQuery("Select * from Employee", Employee.class).getResultList();
	}
	
}
