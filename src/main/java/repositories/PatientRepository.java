package repositories;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import models.Patient;

@ApplicationScoped
public class PatientRepository {
	
	@PersistenceContext(unitName = "HospitalizaDS")
	private EntityManager em;
	
	public Patient save(Patient patient) {
		if (patient.getId() == null) {
			em.persist(patient);
			return patient;
		} else {
			return em.merge(patient);
		}
	}
	
	public List<Patient> findAll() {
		return em.createQuery("SELECT p FROM Patient p", Patient.class).getResultList();
	}
	
	public Patient findById(Integer id) {
		return em.find(Patient.class, id);
	}
	
	public Patient findByCPF (String cpf) {
		try {
			return em.createQuery("SELECT p FROM Patient p WHERE p.cpf = :cpf", Patient.class)
					.setParameter("cpf", cpf)
					.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}
	
	public void delete(Integer id) {
		Patient patient = findById(id);
		if (patient != null) {
			em.remove(patient);
		}
	}
}