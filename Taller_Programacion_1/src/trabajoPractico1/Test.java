package trabajoPractico1;

public class Test {

	
	
	public static void main(String[] args) {
		
		
		//Instancio el grupo
		Grupo grupo12 = new Grupo("Grupo12");

		/*
		 ● Agregale los miembros reales de tu grupo de trabajos prácticos. Agregale uno más,
		ficticio. Cada vez que agregues un integrante el programa debe mostrar el mensaje
		“[nombreIntegrante] fue asignado al grupo [nombreGrupo]”, donde [nombreIntegrante]
		y [nombreGrupo] son, respectivamente, los nombres del nuevo integrante y del grupo.
		 */
		
		grupo12.agregarIntegrante("Francisco Chang");
		System.out.println(" " + " fue asignado al grupo "+ grupo12.getNombre());		
		
		grupo12.agregarIntegrante("dummyIntegrante00");
		System.out.println(" " + " fue asignado al grupo "+ grupo12.getNombre());		
		
		
		grupo12.agregarIntegrante("dummyintegrante01");
		System.out.println(" " + " fue asignado al grupo "+ grupo12.getNombre());		
		
		
		grupo12.agregarIntegrante("dummyFictisio");
		System.out.println(" " + " fue asignado al grupo "+ grupo12.getNombre());
		
		verificarIntegrante(grupo12, "Francisco Chang");
		
		verificarIntegrante(grupo12, "Juan Perez");
		
		
		
		//● Mostrá todos los datos del grupo.
		grupo12.mostrar();
		
		
		
		//● Remové al integrante ficticio para que el grupo quede con los integrantes reales.
		//Luego de removerlo de la lista, mostrá los datos del integrante removido.
				grupo12.removerIntegrante("dummyFictisio");
		System.out.println("dummyFictisio removido de " + grupo12.getNombre());
		
	
		//● Volvé a remover el mismo integrante ficticio.
		System.out.println(grupo12.removerIntegrante("dummyFictisio"));
		//bug tengo null por pantalla dos veces deberia solo ser una
		
		
		
		//● Mostrá de nuevo los datos del grupo, actualizados.
		grupo12.mostrar();
		
		
		//● Vaciá el grupo y volvé a mostrarlo
		grupo12.vaciar();
		grupo12.mostrar();
	}

	
	/*
	 ● Escribí un método del programa principal que compruebe si un integrante
	determinado fue o no agregado al grupo. Probalo tanto con uno que exista como con
	uno que no.
	 */	
	public static void verificarIntegrante(Grupo grupo, String nombreIntegrante) {
		if (grupo.buscarIntegrante(nombreIntegrante) != null) {
	        System.out.println(nombreIntegrante + " esta agregado al " + grupo.getNombre());
	    } else {
	        System.out.println(nombreIntegrante + " no es parte del " + grupo.getNombre());
	    }
			
						
	}
}
