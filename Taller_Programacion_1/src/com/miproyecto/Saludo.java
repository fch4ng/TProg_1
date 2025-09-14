package com.miproyecto;

//Crea una clase Saludo que:
//1. Tenga un método saludar(String nombre)
//2. Tenga un método despedirse()
//3. Los llame desde main()

public class Saludo {
	
	public static void saludar(String nombre) {
		System.out.println("Hola " + nombre + " bienvenido!");
	}
	
	public static void despedirse() {
		System.out.println("Hasta luego");
	}

	public static void main(String[] args) {
		saludar("Maria");
		saludar("Pedro");
		despedirse();

	}

}
