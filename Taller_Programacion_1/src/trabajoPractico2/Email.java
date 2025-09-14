package trabajoPractico2;

public class Email {
	
	/*
	 *EMail cuyo constructor deberá recibir un
	 *único String con el formato “cuenta@dominio.del.mail”. Para llenar los atributos cuenta y
	 *dominio, ambos de tipo String, se deberá usar el método split(separador) de la clase String,
	 *usando la arroba (”@”) como separador. El método getValor() devolverá el String con la
	 *“reconstrucción” de la dirección, utilizando ambos atributos más la arroba.
	 *
	 */

	private String cuenta;
	private String dominio;
	
	public Email(String direccionCompleta) {
		
		String[] partes = direccionCompleta.split("@");
		
		if (partes.length == 2) {
		
			this.cuenta = partes[0];
			this.dominio = partes[1];
		
		}else {
			
			throw new IllegalArgumentException("Email invalido: " + direccionCompleta);
		}
	}

	private String getCuenta() {
		return cuenta;
	}

	private void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	private String getDominio() {
		return dominio;
	}

	private void setDominio(String dominio) {
		this.dominio = dominio;
	}
	
	public String getValor() {
		
		return getCuenta() + "@" + getDominio();
	}
	
}
