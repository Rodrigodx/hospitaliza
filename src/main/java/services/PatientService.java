package services;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import models.Patient;
import repositories.PatientRepository;

@ApplicationScoped
public class PatientService {

	private static final DateTimeFormatter TEMP_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
	
	@Inject
	private PatientRepository repository;
	
	public String generateTemporaryName() {
		return "DESCONHECIDO_" + LocalDateTime.now().format(TEMP_FORMATTER);
	}
	
	@Transactional
	public Patient save(Patient patient) {
		if(patient.getCpf() != null && patient.getCpf().isBlank()) {
			patient.setCpf(null);
		}
		
		if(patient.isTemporaryProfile()) {
			if(patient.getName() == null || patient.getName().isBlank()) {
				patient.setName(generateTemporaryName());
			}
		} else {
			validateCompleteProfile(patient);
		}
		
		return repository.save(patient);
	}
	
	private void validateCompleteProfile(Patient patient) {
        if (patient.getCpf() == null || patient.getCpf().isBlank()) {
            throw new IllegalArgumentException("CPF é obrigatório para pacientes com cadastro definitivo.");
        }
        if (patient.getBirthDate() == null) {
            throw new IllegalArgumentException("Data de nascimento é obrigatória para cadastro definitivo.");
        }
        if (patient.getPhone() == null || patient.getPhone().isBlank()) {
            throw new IllegalArgumentException("Telefone é obrigatório para cadastro definitivo.");
        }
        if (patient.getGender() == null) {
            throw new IllegalArgumentException("Gênero é obrigatório para cadastro definitivo.");
        }
    }
	
	public Patient findById(Integer id) {
		return repository.findById(id);
	}
	
	public Patient findByCPF(String cpf) {
		return repository.findByCPF(cpf);
	}
	
	public List<Patient> findAll(){
		return repository.findAll();
	}
	
	@Transactional
	public void delete (Integer id) {
		repository.delete(id);
	}
}
