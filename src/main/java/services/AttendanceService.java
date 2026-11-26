package services;

import java.time.LocalDateTime;

import enums.AttendanceStatusEnum;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import models.Attendance;
import repositories.AttendanceRepository;

@ApplicationScoped
public class AttendanceService {

	@Inject
	private AttendanceRepository repository;
	
	@Transactional
	public Attendance registerAttendance(Attendance attendance) {
		
		if (attendance.getPatient() == null || attendance.getPatient().getId() == null) {
			throw new IllegalArgumentException("Selecione ou cadastre um paciente antes de abrir o atendimento");
		}
		
		if (attendance.getStatus() == null) {
			attendance.setStatus(AttendanceStatusEnum.WAITING_TRIAGE);
		}
		
		LocalDateTime entry = LocalDateTime.now();
		
		attendance.setEntryTime(entry);
		
		return repository.save(attendance);
	}
}
