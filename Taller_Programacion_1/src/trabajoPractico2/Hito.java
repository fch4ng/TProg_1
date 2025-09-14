package trabajoPractico2;

import java.util.ArrayList;

/*
 * Reutilizando las clases del ejercicio anterior, agregar la clase Hito (con fecha, descripción,
 * personas involucradas) para poder agregar momentos importantes en la vida de la persona
 * (puede tener 0 a N). Un mismo hito puede ser utilizado para más de una persona.
 */

public class Hito {
	
	private String fecha;
	private String descripcion;
	private ArrayList<Persona> personasInvolucradas = new ArrayList<>();
	
	
	public Hito(String fecha, String descripcion) {
		
		setFecha(fecha);
		setDescripcion(descripcion);
	}


	private void setFecha(String fecha) {
		this.fecha = fecha;
	}


	private void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	private void buscarPersonaConHito(PersonaConHito personaConHitoParaAgregar) {
		
		
	}


	public String getFecha() {
		return fecha;
	}
	
	

}
