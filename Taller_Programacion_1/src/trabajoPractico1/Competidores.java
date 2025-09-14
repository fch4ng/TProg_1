package trabajoPractico1;

import java.util.Scanner;
import java.util.ArrayList;

public class Competidores {
	
	private static Scanner input = new Scanner(System.in);

	//declaro atributos
	private String nombre;
	private double mejorTiempo;
	private ArrayList<String> competidores = new ArrayList<>();
	private ArrayList<Double> tiempos = new ArrayList<>();
	private ArrayList<String> ganadores = new ArrayList<>();
	
	//genero el Contructor
	public Competidores(String nombre) {
		this.nombre = nombre;
	}

	
	//metodo para solicitar ingreso de datos de nombre y tiempo de cada competidor
	public void solictarIngresoDatosCompetidor () {
		
		String nombre;
		double tiempoEnSegundos;
		
		System.out.println("Ingrese nombre del competidor");
		nombre = input.nextLine();
		
		System.out.println("Ingrese tiempo en segundos");
		tiempoEnSegundos = Double.parseDouble(input.nextLine());
		
		competidores.add(nombre);
		tiempos.add(tiempoEnSegundos);
	}

	
	//metodo que busca el mejor tiempo
	public double buscadorTiempoGanador () {
		
		double mejorTiempo = Double.MAX_VALUE;
		ganadores.clear();
		
		for (Double tiempo : tiempos) {
	        if (tiempo < mejorTiempo) {
	            mejorTiempo = tiempo;
	        }
	    }
		
		for (int i = 0; i < tiempos.size(); i++) {
			
			if(tiempos.get(i) == mejorTiempo) {
				
				mejorTiempo = tiempos.get(i);
				ganadores.add(competidores.get(i));
				
			}
			
		}
		this.mejorTiempo = mejorTiempo; 
		return mejorTiempo;
	}

	//metodo que muestra resultados por pantalla
	public void mostrarResultados() {
        
        
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Mejor tiempo: " + mejorTiempo + " segundos");
        System.out.println("Ganador(es):");
        for (String ganador : ganadores) {
            System.out.println("  - " + ganador);
        }
    }
	
}
