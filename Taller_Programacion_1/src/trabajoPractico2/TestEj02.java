package trabajoPractico2;

public class TestEj02 {
	
public static void main(String[] args) {
		
		NumeroTelefonico celularMessi0 = new NumeroTelefonico(549, 11, 41112222, TipoDeLinea.CELULAR);
		NumeroTelefonico celularMessi1 = new NumeroTelefonico(168, 032, 4445678, TipoDeLinea.CELULAR);
			NumeroTelefonico fijoMessi = new NumeroTelefonico(154, 11, 445472, TipoDeLinea.FIJO);
		   			 Email emailMessi0 = new Email("lio@messi.com");
		   			 Email emailMessi1 = new Email("liomessi_newells@hotmail.com");
		   			  Mascota mascota0 = new Mascota("Pluto", "Perro");
		   			  Mascota mascota1 = new Mascota("Felix", "Gato");
		   			  Mascota mascota2 = new Mascota("Bugs", "Conejo");
		   PersonaConMascota persona01 = new PersonaConMascota("Lionel", "Messi");
		
		persona01.agregarNumeroDeTelefono(celularMessi0);
		persona01.agregarNumeroDeTelefono(celularMessi1);
		persona01.agregarNumeroDeTelefono(fijoMessi);
		persona01.agregarEmail(emailMessi0);
		persona01.agregarEmail(emailMessi1);
		persona01.agregarMascota(mascota0);
		persona01.agregarMascota(mascota1);
		persona01.agregarMascota(mascota2);
		
		persona01.mostrarTodo();


}

}
