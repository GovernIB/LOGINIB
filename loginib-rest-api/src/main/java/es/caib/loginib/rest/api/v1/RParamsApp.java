package es.caib.loginib.rest.api.v1;

import java.util.List;

import io.swagger.annotations.ApiModelProperty;

/**
 * Respuesta params.
 *
 * @author indra
 *
 */
public final class RParamsApp {

	/**
	 * Parametros.
	 */
	@ApiModelProperty(value = "Parametros", required = true)
	private List<RParamApp> parametros;

	public List<RParamApp> getParametros() {
		return parametros;
	}

	public void setParametros(final List<RParamApp> parametros) {
		this.parametros = parametros;
	}


	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("{\"parametros\":[");
		if (parametros != null) {
			for (int i = 0; i < parametros.size(); i++) {
				sb.append(parametros.get(i).toString());
				if (i < parametros.size() - 1) {
					sb.append(",");
				}
			}
		}
		sb.append("]}");
		return sb.toString();
	}
}
