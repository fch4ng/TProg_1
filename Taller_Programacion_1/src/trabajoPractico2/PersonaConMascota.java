package trabajoPractico2;

import java.util.ArrayList;

class PersonaConMascota extends Persona {
	
	private ArrayList<Mascota> mascotas;

	public PersonaConMascota(String nombre, String apellido) {
		super(apellido, nombre);
		
	}
	
	public String buscarMascota(String nombre) {
		
		String nombreMascotaBuscada= null;
		
		for(int i = 0; i< mascotas.size(); i++) {
			if(mascotas.get(i).getNombre().equals(nombre)) {
				nombreMascotaBuscada = nombre;
			}
		}
		return nombreMascotaBuscada;
	}
	
	public void agregarMascota(Mascota mascotaParaAgregar) {
		
		if(buscarMascota(mascotaParaAgregar.getNombre()) == null) {
			
			mascotas.add(mascotaParaAgregar);
			
		}else {
			
			System.out.println("Mascota ya existente");
						
			}
			
		}
	
	public void mostrarTodo() {
		
		super.mostrarTodo();
		
		System.out.println("Mascotas: ");
		
			if(mascotas.isEmpty()) {
				
				System.out.println(" (sin mascotas)");
			
			}else {
				
				for(Mascota mascota : mascotas) {
					System.out.println(" " + mascota);
				}
			}
		
		
		
	}
	
	
}


