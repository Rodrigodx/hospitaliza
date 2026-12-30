package models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import enums.AttendanceStatusEnum;
import enums.AttendanceTypeEnum;
import enums.RiskLevelEnum;

@Entity
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Enumerated(EnumType.STRING)
    @Column(name = "attendance_type", nullable = false)
    private AttendanceTypeEnum type;
    
    @Column(nullable = false, name = "entry_time")
    private LocalDateTime entryTime;

    @Column(length = 500, name = "chief_complaint")
    private String chiefComplaint;


    @Enumerated(EnumType.STRING)
    @Column(name = "risk_level")
    private RiskLevelEnum riskLevel;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Employee doctor;

    @ManyToOne
    @JoinColumn(name = "triage_nurse_id")
    private Employee triageNurse;
    
    @ManyToOne
    @JoinColumn(name = "receptionist_id")
    private Employee receptionist;

    @Column(length = 1000, name = "medical_notes")
    private String medicalNotes;

    @Column(name = "discharge_time")
    private LocalDateTime dischargeTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AttendanceStatusEnum status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public LocalDateTime getEntryTime() {
		return entryTime;
	}

	public void setEntryTime(LocalDateTime entryTime) {
		this.entryTime = entryTime;
	}

	public String getChiefComplaint() {
		return chiefComplaint;
	}

	public void setChiefComplaint(String chiefComplaint) {
		this.chiefComplaint = chiefComplaint;
	}

	public RiskLevelEnum getRiskLevel() {
		return riskLevel;
	}

	public void setRiskLevel(RiskLevelEnum riskLevel) {
		this.riskLevel = riskLevel;
	}

	public Employee getDoctor() {
		return doctor;
	}

	public void setDoctor(Employee doctor) {
		this.doctor = doctor;
	}
	
	public Employee getTriageNurse() {
		return triageNurse;
	}

	public void setTriageNurse(Employee triageNurse) {
		this.triageNurse = triageNurse;
	}
	
	public Employee getReceptionist() {
	    return receptionist;
	}

	public void setReceptionist(Employee receptionist) {
	    this.receptionist = receptionist;
	}

	public String getMedicalNotes() {
		return medicalNotes;
	}

	public void setMedicalNotes(String medicalNotes) {
		this.medicalNotes = medicalNotes;
	}

	public LocalDateTime getDischargeTime() {
		return dischargeTime;
	}

	public void setDischargeTime(LocalDateTime dischargeTime) {
		this.dischargeTime = dischargeTime;
	}

	public AttendanceStatusEnum getStatus() {
		return status;
	}

	public void setStatus(AttendanceStatusEnum status) {
		this.status = status;
	}

	public AttendanceTypeEnum getType() {
		return type;
	}

	public void setType(AttendanceTypeEnum type) {
		this.type = type;
	}
	
	
}