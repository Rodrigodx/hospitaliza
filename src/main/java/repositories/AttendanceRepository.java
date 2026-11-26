package repositories;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import models.Attendance;

@ApplicationScoped
public class AttendanceRepository {

	@PersistenceContext (unitName = "HospitalizaDS")
	private EntityManager em;
	
	public Attendance save(Attendance attendance) {
		if(attendance.getId() == null) {
			em.persist(attendance);
			return attendance;
		}else{
			return em.merge(attendance);
		}
	}
}
