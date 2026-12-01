package es.caib.loginib.core.api.exception;


import es.caib.loginib.core.api.model.comun.ListaPropiedades;

/**
 * Excepcion que indica que no esta bien configurado la parte de procesos.
 *
 * @author Indra
 *
 */
@SuppressWarnings("serial")
public class ProcesoConfiguracionException extends ServiceRollbackException {


    /**
     * Constructor ProcesoConfiguracionException.
     *
     * @param messageSNRE
     *            Mensaje
     */
    public ProcesoConfiguracionException(final String messageSNRE) {
        super(messageSNRE);
    }

}
