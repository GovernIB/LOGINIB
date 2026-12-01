package es.caib.loginib.core.service;

import es.caib.loginib.core.api.service.SystemService;
import es.caib.loginib.core.interceptor.NegocioInterceptor;
import es.caib.loginib.core.service.repository.dao.ProcesoDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SystemServiceImpl implements SystemService {

	/** Procesos DAO. */
	@Autowired
	private ProcesoDao procesosDao;

	/** Log. */
	private static Logger log = LoggerFactory.getLogger(SystemServiceImpl.class);

	@Override
	@NegocioInterceptor
	public boolean verificarMaestro(final String instancia) {
		return procesosDao.verificarMaestro(instancia);
	}

}
