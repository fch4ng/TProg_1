package trabajoPractico2;

// 0 a N Mascotas (contiene el nombre y el tipo de animal, ambos String). 

public class Mascota {
	
	private String nombre;
	private String tipoAnimal;
	
	public Mascota(String nombre, String tipoAnimal) {
	
		this.nombre = nombre;
		this.tipoAnimal = tipoAnimal;
	}

	public String getNombre() {
		return nombre;
	}

	public String getTipoAnimal() {
		return tipoAnimal;
	}

	@Override
	public String toString() {
		return tipoAnimal + " ," + nombre;
	}
	
	
	
	

}
