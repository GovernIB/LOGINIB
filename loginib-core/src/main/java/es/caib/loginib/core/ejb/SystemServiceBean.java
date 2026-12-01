package es.caib.loginib.core.ejb;

import es.caib.loginib.core.api.service.SystemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ejb.interceptor.SpringBeanAutowiringInterceptor;

import javax.annotation.security.PermitAll;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.interceptor.Interceptors;

@Stateless
@Interceptors(SpringBeanAutowiringInterceptor.class)
@TransactionAttribute(value = TransactionAttributeType.NOT_SUPPORTED)
public class SystemServiceBean implements SystemService {

	@Autowired
	private SystemService systemService;

	@Override
	@PermitAll
	public boolean verificarMaestro(final String instancia) {
		return systemService.verificarMaestro(instancia);
	}

}
