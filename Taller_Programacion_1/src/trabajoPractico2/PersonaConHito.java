package trabajoPractico2;

import java.util.ArrayList;

class PersonaConHito extends Persona {
	
	private ArrayList<Hito> hitos;

	public PersonaConHito(String nombre, String apellido) {
		super(apellido, nombre);
		
	}
	
	public String buscarHito(String fechaBuscada) {
		
		String fechaHitoBuscado= null;
		
		for(int i = 0; i< hitos.size(); i++) {
			if(hitos.get(i).getFecha().equals(fechaBuscada)) {
				fechaHitoBuscado = fechaBuscada;
			}
		}
		return fechaBuscada;
	}
	
	public void agregarHito(Hito hitoParaAgregar) {
		
		if(buscarHito(hitoParaAgregar.getFecha()) == null) {
			
			hitos.add(hitoParaAgregar);
			
		}else {
			
			System.out.println("Hito ya existente");
						
			}
			
		}
	

}
