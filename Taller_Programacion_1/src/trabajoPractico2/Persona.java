package trabajoPractico2;

import java.util.ArrayList;

public class Persona {
	
	/*Persona (su constructor recibe apellido y nombre) podrá contener de 0 a N teléfonos y de
	 *0 a N emails. Su método mostrarTodo() debe mostrar por pantalla el contenido completo de la
	 *persona
	 * 
	 */
	
	private String nombre;
	private String apellido;
	private ArrayList<NumeroTelefonico> numerosTelefonicos = new ArrayList<>();
	private ArrayList<Email> emails = new ArrayList<>();
	
	public Persona(String nombre, String apellido) {
		
		setNombre(nombre);
		setApellido(apellido);
	}
	
	private String getNombre() {
		return nombre;
	}

	private String getApellido() {
		return apellido;
	}

	private void setNombre(String nombre) {
		this.nombre = nombre;
	}

	private void setApellido(String apellido) {
		this.apellido = apellido;
	}
	
	public NumeroTelefonico buscarNumeroTelefonico(NumeroTelefonico numeroBuscado) {
		
		NumeroTelefonico numeroEncontrado = null;
		
		for (int i = 0; i < numerosTelefonicos.size(); i++) {
			
			if(numerosTelefonicos.get(i) == numeroBuscado) {
				numeroEncontrado = numeroBuscado;
			}
			
		}
		return numeroEncontrado;
	}
	
	public void agregarNumeroDeTelefono(NumeroTelefonico numeroParaAgregar) {
		if(buscarNumeroTelefonico(numeroParaAgregar) == null) {
			
			numerosTelefonicos.add(numeroParaAgregar);
						
		}else {
			
			System.out.println("Numero previamente agregado");
		}
	}

	public Email buscarEmail(Email direccionEmail) {
		
		Email emailEncontrado = null;
		
		for (Email email : emails) {
			
			if(email.getValor().equals(direccionEmail)) {
				emailEncontrado = direccionEmail;
			}
			
		}
		return emailEncontrado;
	}
	
	public void agregarEmail(Email emailParaAgregar) {
		if(buscarEmail(emailParaAgregar) == null) {
			
			emails.add(emailParaAgregar);
						
		}else {
			
			System.out.println("Email previamente agregado");
		}
	}

	private void mostrarNumeroTelefonico() {
		
		NumeroTelefonico numeroTelefonicoEnPosicionBuscada = null;
		
		for (int i = 0; i < numerosTelefonicos.size(); i++) {
				
			numeroTelefonicoEnPosicionBuscada = numerosTelefonicos.get(i);
			
			System.out.println(numeroTelefonicoEnPosicionBuscada.getTipo() + ": " + numeroTelefonicoEnPosicionBuscada.getValor());			
		
		}
	}
	
	private void mostrarEmail() {
		
		Email emailEnPosicionBuscada = null;
		
		for (int i = 0; i < emails.size(); i++) {
				
			emailEnPosicionBuscada = emails.get(i);
			
			System.out.println(emailEnPosicionBuscada.getValor());			
		
		}
	}
	
	public void mostrarTodo() {
		
		System.out.println(getApellido() + "," + getNombre());
		
		System.out.println("Telefonos");
		mostrarNumeroTelefonico();
		
		System.out.println("Emails: ");
		mostrarEmail();
	}
	
}
