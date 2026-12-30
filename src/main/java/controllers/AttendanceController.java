package controllers;

import java.io.Serializable;

import enums.AttendanceTypeEnum;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.ws.rs.NotFoundException;
import models.Attendance;
import models.Patient;
import services.AttendanceService;
import services.PatientService;

@ViewScoped
@Named
public class AttendanceController implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Attendance attendance;
	
	private String searchCPF;
	
	public AttendanceTypeEnum[] getAttendanceType() {
        return AttendanceTypeEnum.values();
    }
	
	@Inject
	private AttendanceService service;
	
	@Inject
	private PatientService patientService;
	
	@Inject
	private CurrentEmployeeBean currentEmployeeBean;
	
	@PostConstruct
	public void init() {
		this.attendance = new Attendance();
	}
	
	public void searchPatient() {
		Patient found = patientService.findByCPF(searchCPF);
		if(found != null) {
			this.attendance.setPatient(found);
		}else {
			throw new NotFoundException("Paciente não encontrado");
		}
	}
	
	public void registerAttendance() {
	    FacesContext context = FacesContext.getCurrentInstance();
	    
	    Long employeeId = currentEmployeeBean.getCurrentEmployeeId();
	    if(employeeId == null) {
	    	if(!context.getResponseComplete()) {
	    		context.addMessage(null, 
	    				new FacesMessage(FacesMessage.SEVERITY_ERROR, "Sessão inválida",
	    	                    "Não foi possível identificar o colaborador logado."));
	    	}
	    	return;
	    }
	    
	    try {
	        service.registerAttendance(attendance, employeeId);
	        context.addMessage(null,
	            new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Atendimento aberto com sucesso!"));
	        this.attendance = new Attendance();
	        this.searchCPF = null;
	    } catch (IllegalArgumentException e) {
	        context.addMessage(null,
	            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Atenção", e.getMessage()));
	    }
	}

	public Attendance getAttendance() {
		return attendance;
	}

	public void setAttendance(Attendance attendance) {
		this.attendance = attendance;
	}

	public void setSearchCPF(String searchCPF) {
		this.searchCPF = searchCPF;
	}

	public String getSearchCPF() {
		return searchCPF;
	}
}
