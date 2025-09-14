package com.miproyecto;

import java.util.ArrayList;

public class PracticaArrayList {

	public static void main(String[] args) {
		
		ArrayList<String> frutas = new ArrayList<>();
		
		frutas.add("Manzana");
		frutas.add("Banana");
		frutas.add("Cereza");
		
		System.out.println("Tengo " + frutas.size() + " frutas");
		
		String primera = frutas.get(0);
		System.out.println("Primera fruta " + primera);
		
		System.out.println("Lista completa: " + frutas);

	}

}
//Fecha: 2025-08-13
//Tema del día: ARRAYLIST: INTRODUCCIÓN
//Objetivo: repaso "Hola" / diferencia entre array y ArrayList / crear ArrayList vacio / metodos get() y add()