package com.miproyecto;

import java.util.ArrayList;

public class ListaDeCompras {

	public static void main(String[] args) {
		
		ArrayList<String> compras = new ArrayList<>();
		
		compras.add("Leche");
		compras.add("Pan");
		compras.add("Huevos");
		compras.add("Queso");
		compras.add("Yogurt");
		
		System.out.println("Items a comprar " + compras.size());
		
		System.out.println("Primero: " + compras.get(0));
		System.out.println("Ultimo: " + compras.get(compras.size()-1));
		
		System.out.println("\nList completa:");
		for (int i = 0; i < compras.size(); i++) {
			System.out.println((i + 1) + ". " + compras.get(i));
		}
		
	}

}
//Fecha: 2025-08-13
//Tema del día: ARRAYLIST: INTRODUCCIÓN
//Objetivo: repaso "Hola" / diferencia entre array y ArrayList / crear ArrayList vacio / metodos get() y add()