package controllers;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.wildfly.security.http.oidc.OidcSecurityContext;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;

@Named
@RequestScoped
public class UserSessionController {

	public void logout() {
        try {
            ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
            HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();

            // 1. Captura o contexto OIDC e o ID Token ANTES de destruir a sessão
            OidcSecurityContext oidcContext = (OidcSecurityContext) request
                    .getAttribute(OidcSecurityContext.class.getName());
            String idToken = (oidcContext != null) ? oidcContext.getIDTokenString() : null;

            // 2. Encerra a sessão local no WildFly
            externalContext.invalidateSession();

            // 3. Monta a URL de retorno codificada e redireciona para o Single Sign-Out
            String postLogoutUri = URLEncoder.encode("http://localhost:8080/hospitaliza/", StandardCharsets.UTF_8);
            String logoutUrl = "http://localhost:8180/realms/hospitaliza/protocol/openid-connect/logout"
                    + "?post_logout_redirect_uri=" + postLogoutUri;

            if (idToken != null) {
                logoutUrl += "&id_token_hint=" + idToken;
            } else {
                logoutUrl += "&client_id=hospitaliza-web";
            }

            externalContext.redirect(logoutUrl);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
}
