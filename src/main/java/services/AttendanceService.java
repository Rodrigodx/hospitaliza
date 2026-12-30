package services;

import java.time.LocalDateTime;

import enums.AttendanceStatusEnum;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import models.Attendance;
import models.Employee;
import repositories.AttendanceRepository;
import repositories.EmployeeRepository;

@ApplicationScoped
public class AttendanceService {

	@Inject
	private AttendanceRepository repository;

	@Inject
	private EmployeeRepository employeeRepository;

	@Transactional
	public Attendance registerAttendance(Attendance attendance, Long employeeId) {
		if (employeeId == null) {
			throw new IllegalArgumentException("Sessão inválida: colaborador não identificado.");
		}

		Employee author = employeeRepository.findById(employeeId);
		if (author == null) {
			throw new IllegalArgumentException("Colaborador não encontrado.");
		}

		if (!author.isActive()) {
			throw new IllegalArgumentException("Colaborador inativo não pode registrar atendimentos.");
		}

		if (attendance.getPatient() == null || attendance.getPatient().getId() == null) {
			throw new IllegalArgumentException("Selecione ou cadastre um paciente antes de abrir o atendimento.");
		}

		if (attendance.getStatus() == null) {
			attendance.setStatus(AttendanceStatusEnum.WAITING_TRIAGE);
		}

		attendance.setReceptionist(author);
		attendance.setEntryTime(LocalDateTime.now());

		return repository.save(attendance);
	}
}