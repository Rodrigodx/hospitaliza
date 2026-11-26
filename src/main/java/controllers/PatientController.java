package controllers;

import java.io.Serializable;

import enums.AttendanceTypeEnum;
import enums.GenderEnum;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import models.Patient;
import services.PatientService;

@Named
@ViewScoped
public class PatientController implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Patient patient;
	
	public GenderEnum[] getGender() {
        return GenderEnum.values();
    }
	
	@Inject
	private PatientService service;
	
	@Inject
	private AttendanceController attendanceController;
	
	@PostConstruct
    public void init() {
        this.patient = new Patient();
    }
	
	public void onEmergencyChange() {
		if (patient.isTemporaryProfile()) {
			if(patient.getName() == null || patient.getName().isBlank()) {
				patient.setName(service.generateTemporaryName());
			}
		} else if (patient.getName() != null && patient.getName().startsWith("DESCONHECIDO_")) {
			patient.setName(null);
		}
	} 
	
	public void patientRegister() {
		FacesContext context = FacesContext.getCurrentInstance();
        try {
            Patient savedPatient = service.save(patient);

            attendanceController.getAttendance().setPatient(savedPatient);
            if (patient.isTemporaryProfile()) {
                attendanceController.getAttendance().setType(AttendanceTypeEnum.EMERGENCY);
            }

            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Paciente cadastrado com sucesso."));

            this.patient = new Patient();
        } catch (IllegalArgumentException e) {
            context.validationFailed();
            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro de Validação", e.getMessage()));
        }
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}
}
