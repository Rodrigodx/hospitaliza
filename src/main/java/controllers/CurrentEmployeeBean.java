package controllers;

import java.io.IOException;
import java.io.Serializable;

import org.wildfly.security.http.oidc.OidcSecurityContext;

import enums.EmployeeRole;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import models.Employee;
import services.EmployeeSyncService;

@Named
@SessionScoped
public class CurrentEmployeeBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Inject
	private EmployeeSyncService employeeSyncService;

	private Employee currentEmployee;

	public void ensureSynced() {
		if (currentEmployee != null) {
			return;
		}

		FacesContext facesContext = FacesContext.getCurrentInstance();
		if (facesContext == null) {
			return;
		}

		ExternalContext externalContext = facesContext.getExternalContext();
		Object rawRequest = externalContext.getRequest();
		HttpServletRequest request = (HttpServletRequest) rawRequest;
		if (!(rawRequest instanceof HttpServletRequest)) {
			return;
		}

		if (request.getUserPrincipal() == null) {
			return;
		}

		OidcSecurityContext oidcContext = (OidcSecurityContext) request
				.getAttribute(OidcSecurityContext.class.getName());
		if (oidcContext == null) {
			redirectAndStop(facesContext, externalContext, "/access-denied.xhtml");
			return;
		}

		EmployeeRole role = resolveHighestRole(request);
		if (role == null) {
			redirectAndStop(facesContext, externalContext, "/access-denied.xhtml");
			return;
		}

		var idToken = oidcContext.getIDToken();
		String sub = idToken.getSubject();
		String name = idToken.getName();
		String email = idToken.getEmail();

		Employee synced = employeeSyncService.syncEmployee(sub, name, email, role);

		if (!synced.isActive()) {
			this.currentEmployee = null;
			externalContext.invalidateSession();
			redirectAndStop(facesContext, externalContext, "/access-denied.xhtml?reason=inactive");
			return;
		}

		this.currentEmployee = synced;
	}

	private EmployeeRole resolveHighestRole(HttpServletRequest request) {
		if (request.isUserInRole("ADMIN")) {
			return EmployeeRole.ADMIN;
		}
		if (request.isUserInRole("DOCTOR")) {
			return EmployeeRole.DOCTOR;
		}
		if (request.isUserInRole("NURSE")) {
			return EmployeeRole.NURSE;
		}
		if (request.isUserInRole("RECEPTION")) {
			return EmployeeRole.RECEPTIONIST;
		}
		return null;
	}

	private void redirectAndStop(FacesContext facesContext, ExternalContext externalContext,
			String contextRelativePath) {
		try {
			externalContext.redirect(externalContext.getRequestContextPath() + contextRelativePath);
			facesContext.responseComplete();
		} catch (IOException e) {
			throw new IllegalStateException("Falha ao redirecionar para " + contextRelativePath, e);
		}
	}
	
	public Employee getCurrentEmployee() {
        ensureSynced();
        return currentEmployee;
    }
	
	public void setCurrentEmployee(Employee currentEmployee) {
		this.currentEmployee = currentEmployee;
	}

    public Long getCurrentEmployeeId() {
        Employee employee = getCurrentEmployee();
        return employee != null ? employee.getId() : null;
    }
}
