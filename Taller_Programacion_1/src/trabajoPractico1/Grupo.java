package trabajoPractico1;

import java.util.ArrayList;

public class Grupo {
	
	
	//declaro los atributos de la clase
	private String nombre;
	private ArrayList<String> integrantes = new ArrayList<>();
	
	
	//public Grupo(String nombre) Es el constructor. Debe inicializar correctamente
	//los atributos de la clase.
	public Grupo(String nombre) {
		setNombre(nombre);
		
	}

	//public String getNombre() Devuelve el nombre del grupo.
	public String getNombre() {
		return nombre;
	}

	//private void setNombre(String nombre) Setea el nombre del	grupo a partir del parámetro recibido.
	private void setNombre(String nombre) {
		this.nombre = nombre;
	}
		
	//public int getCantidadIntegrantes() Devuelve la cantidad actual de integrantes del grupo.
	public int getCantidadIntegrantes() {
		return integrantes.size();
	}
	
	//public String buscarIntegrante(String nombre) Busca al integrante del grupo cuyo
	//nombre coincida con el parámetro de entrada. En caso de que haya coincidencia, lo
	//devuelve; caso contrario, el método devolverá null.
	public String buscarIntegrante(String nombre) {
		String nombreBuscado = null;
		for (int i = 0; i < integrantes.size(); i++) {
			
			if(integrantes.get(i).equals(nombre)) {
				nombreBuscado = nombre;
			}
			
		}
		return nombreBuscado;
	}
	
	//sobrecargo el metodo buscarIntegrante para que devuelva un int cuando se ingresa un String como parametro
	public int buscarPosicionDelIntegrante(String nombre) {
		int  posicionBuscada = -1;
		for (int i = 0; i < integrantes.size(); i++) {
			
			if(integrantes.get(i).equals(nombre)) {
				posicionBuscada = i;
			}
			
		}
		return posicionBuscada;
	}
	
	//creo nuevo buscador que ingresa posicion por parametro y devuelve un nombre
	public String buscarIntegrantePorPosicion(int posicionBuscada) {
		
		String nombreEnPosicionBuscada = null;
		   int posicionBuscadaMenosUno = posicionBuscada -1;
		   
		   if (posicionBuscada >= 0 && posicionBuscada < integrantes.size()) {
		        		   
				   for (int i = 0; i < integrantes.size(); i++) {
					
					if( posicionBuscadaMenosUno == i) {
						
						nombreEnPosicionBuscada = integrantes.get(i);
								
									
					}else {
		
						System.out.println(nombreEnPosicionBuscada);
					
				          }
					}
		   }
		return nombreEnPosicionBuscada;
	}
	
	
	
	// public void agregarIntegrante(String nombreIntegrante) Agrega al grupo el nombre
	//de un nuevo integrante, siempre y cuando éste no haya sido cargado con anterioridad.
	//Cuando ya exista, no debe volver a agregarlo.
	public void agregarIntegrante(String nombreParaAgregar) {
		if(buscarIntegrante(nombreParaAgregar) == null) {
			
			integrantes.add(nombreParaAgregar);
						
		}else {
			
			System.out.println("Nombre ya existente");
		}
	}
	
	
	
	//private int obtenerPosicionIntegrante(String nombreIntegrante) Devuelve la posición
	//en el grupo del integrante cuyo nombre se ha recibido por parámetro. En caso de no
	//encontrarlo devolverá -1.
	public void obtenerPosicionIntegrante(String nombreIntegrante) {
		
		int posicionDelIntegrante = 0;
		
		posicionDelIntegrante = buscarPosicionDelIntegrante(nombreIntegrante);
		
		if( posicionDelIntegrante != -1 ) {
			
			System.out.println(posicionDelIntegrante);
			
		}else {
			
			System.out.println(posicionDelIntegrante);
		}
	}
	
	
	
	//public String obtenerIntegrante(int posicion) Recibe un valor entero que representa la
	//posición del integrante en la lista (entero igual o mayor que 1) y devuelve el integrante
	//guardado en (posicion - 1) dentro de la colección de integrantes. Si el integrante no
	//existe se debe devolver null.
	public String obtenerIntegrante(int posicion) {
		String nombreEnPosicion = null;
		
		if (posicion >= 1 && posicion <= integrantes.size()) {

			nombreEnPosicion = buscarIntegrantePorPosicion(posicion);
	    }
		
		
		
	return nombreEnPosicion;	
	}
	
	
	
	
	//public String removerIntegrante(String nombreIntegrante) Remueve de la colección
	//de integrantes a aquel cuyo nombre coincide con el nombre recibido como parámetro.
	//Si lo encontró, luego de removerlo debe devolverlo con return, y si no debe devolver
	//null.
	public String removerIntegrante(String nombreIntegrante) {
		
		String nombreRemovido = null;
		
	        if(buscarIntegrante(nombreIntegrante) == null) {
				
	        	System.out.println(nombreRemovido);
							
			}else {
				
				nombreRemovido = buscarIntegrante(nombreIntegrante);
				
				integrantes.remove(nombreRemovido);
			}
		
		
		return nombreRemovido;
	}
	
	
	
	//private void mostrarIntegrantes() Muestra por consola la cantidad de integrantes y
	//los nombres de cada uno de ellos.
	private void mostrarIntegrantes() {
		
		System.out.println("La cantindad de integrantes " + getCantidadIntegrantes());
		
		for (int i = 0; i < integrantes.size(); i++) {
			
			System.out.println("Nombre de Integrante " + i + obtenerIntegrante(i));
		}
		
	}
	
	
	
	//public void mostrar() Muestra por consola el nombre del grupo, la cantidad de
	//integrantes y el nombre de cada uno de ellos.
	public void mostrar() {
		
		System.out.println("\nGrupo: " + getNombre());
		
		System.out.println("La cantindad de integrantes " + getCantidadIntegrantes());
		
		for (int i = 0; i < integrantes.size(); i++) {
			
			System.out.println("  " + (i + 1) + ". " + integrantes.get(i));
		}
	}
	
	
	
	//public void vaciar() Elimina todos los elementos de la lista
	//de integrantes.
	public void vaciar() {
		
		integrantes.clear();
	}
	
	
	
}
