package trabajoPractico2;

public class TestEj01 {

	public static void main(String[] args) {
		
		NumeroTelefonico celularMessi0 = new NumeroTelefonico(549, 11, 41112222, TipoDeLinea.CELULAR);
		NumeroTelefonico celularMessi1 = new NumeroTelefonico(168, 032, 4445678, TipoDeLinea.CELULAR);
			NumeroTelefonico fijoMessi = new NumeroTelefonico(154, 11, 445472, TipoDeLinea.FIJO);
					  Email emailMessi = new Email("lio@messi.com");
					  Persona persona0 = new Persona("Lionel", "Messi");
		
		persona0.agregarNumeroDeTelefono(celularMessi0);
		persona0.agregarNumeroDeTelefono(celularMessi1);
		persona0.agregarNumeroDeTelefono(fijoMessi);
		persona0.agregarEmail(emailMessi);
		
		persona0.mostrarTodo();

	}

}
//consulta deberia cambiar int a String para Constructor de NumeroTelefonico para corregir error de octal/integer?