package trabajoPractico1;

import java.util.Scanner;

public class Test2 {
	
	private static Scanner input = new Scanner(System.in);
	
	/*
	 Para los Juegos Olímpicos de la Juventud nos pidieron un programa con el cual podamos
	 calcular quién fue el ganador de una carrera. Para eso ingresaremos un atleta y los
	 segundos que ha empleado (con decimales) para recorrer la distancia de una especialidad
	 determinada. Se debe tener en cuenta que puede haber más de un ganador (sus tiempos
	 empleados fueron los mismos).
	 */

	public static void main(String[] args) {
		
		
		
		//Instancio el clase Competidores
		Competidores carrera100Metros = new Competidores("Carrera_100_Metros");
		
		//Agrego competidores y sus tiempos
		System.out.println("Ingrese cantidad de competidores");
		int cantidadDeCompetidores = Integer.parseInt(input.nextLine());
		
		for(int i = 0; i < cantidadDeCompetidores; i++) {
			
			carrera100Metros.solictarIngresoDatosCompetidor();
			
		}
		
		//calculo los mejores tiempos
		carrera100Metros.buscadorTiempoGanador();
		
		//muestro el resultado por pantalla
		carrera100Metros.mostrarResultados();
		

	}

}
