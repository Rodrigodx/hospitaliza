package config;

import enums.EmployeeRole;
import jakarta.faces.convert.EnumConverter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = EmployeeRole.class)
public class RoleConverter extends EnumConverter{

	public RoleConverter() {
		super(EmployeeRole.class);
	}
}
