package models;

import java.time.LocalDate;

import enums.GenderEnum;
import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@Entity
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Nome não pode ser nulo ou vazio.")
	private String name;
	
	@Column(unique = true)
	private String cpf;
	
	@Past
	@JsonbDateFormat(value = "dd/MM/yyyy")
	@Column(name = "birth_date")
	private LocalDate birthDate;
	
	@Size(min = 11, max = 20)
	private String phone;
	
	private String address;
	
	@Enumerated(EnumType.STRING)
	private GenderEnum gender;
	
	@Column(nullable = false, name = "temporary_profile")
	private boolean temporaryProfile = false;
	
	@ManyToOne
	@JoinColumn(name = "merged_into_patient_id")
	private Patient mergedInto;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public GenderEnum getGender() {
		return gender;
	}

	public void setGender(GenderEnum gender) {
		this.gender = gender;
	}

	public boolean isTemporaryProfile() {
		return temporaryProfile;
	}

	public void setTemporaryProfile(boolean temporaryProfile) {
		this.temporaryProfile = temporaryProfile;
	}

	public Patient getMergedInto() {
		return mergedInto;
	}

	public void setMergedInto(Patient mergedInto) {
		this.mergedInto = mergedInto;
	}
	
	
}
