package trabajoPractico2;

public class NumeroTelefonico {
	
	/*
	 * NumeroTelefonico, la cual tiene como atributos numéricos característica,
	 *numeroDeAbonado y codigoDePais, además un atributo de tipo TIpoDeLinea que indicará el
	 *tipo de línea (CELULAR, FIJO, FAX). Generar los constructores por defecto y parametrizado y
	 *los setters y getters que creas necesarios. Tiene también un método llamado getValor() que
	 *devolverá un String en formato “(+PPP) CCCC-AAAA”, donde +PPP es un signo más (+)
	 *seguido por el código del país. 
	 * 
	 */
	
	private int caracteristica;
	private int numeroDeAbonado;
	private int codigoDePais;
	private TipoDeLinea tipo;
	
	
	public NumeroTelefonico() {
		
		this.caracteristica = 00;
		this.numeroDeAbonado = 0;
		this.codigoDePais = 0;
		this.tipo = TipoDeLinea.FIJO;
	}
	
	
	public NumeroTelefonico(int codigoDePais, int caracteristica, int numeroDeAbonado, TipoDeLinea tipo) {
		
		setCodigoDePais(codigoDePais);
		setCaracteristica(caracteristica);
		setNumeroDeAbonado(numeroDeAbonado);
		setTipo(tipo);
	}
	
		
	private int getCaracteristica() {
		return caracteristica;
	}

	private void setCaracteristica(int caracteristica) {
		this.caracteristica = caracteristica;
	}

	private int getNumeroDeAbonado() {
		return numeroDeAbonado;
	}

	private void setNumeroDeAbonado(int numeroDeAbonado) {
		this.numeroDeAbonado = numeroDeAbonado;
	}

	private int getCodigoDePais() {
		return codigoDePais;
	}

	private void setCodigoDePais(int codigoDePais) {
		this.codigoDePais = codigoDePais;
	}

	TipoDeLinea getTipo() {
		return tipo;
	}

	private void setTipo(TipoDeLinea tipo) {
		this.tipo = tipo;
	}
	
	public String getValor() {
		
		return ("+(" +getCodigoDePais() + ") " + getCaracteristica() + "-"  + getNumeroDeAbonado());
		
	}


}
