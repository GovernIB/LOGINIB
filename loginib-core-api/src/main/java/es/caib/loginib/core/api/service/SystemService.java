package es.caib.loginib.core.api.service;

/**
 * Servicio funcionalidades sistema.
 *
 * @author Indra
 *
 */
public interface SystemService {

	/**
	 * Verifica si es maestro
	 *
	 * @param instancia instancia
	 * @return si es maestro
	 */
	boolean verificarMaestro(String instancia);

}
