package repositories;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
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
	
	public Employee findById(Long id) {
		return em.find(Employee.class, id);
	}
	
	public Optional<Employee> findBySub(String sub) {
		try {
			Employee employee = em.createQuery("SELECT e FROM Employee e WHERE e.sub = :sub", Employee.class)
				.setParameter("sub", sub)
				.getSingleResult();
			return Optional.of(employee);
		} catch (NoResultException e) {
			return Optional.empty();
		}
	}	
}
