/*
 * Objetivo: Comprobar mayor de edad
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 18/11/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int edad;
		
		System.out.println("Dime tu edad: ");
		edad = teclado.nextInt();
		
		if (esMayorEdad(edad) == true) {
			System.out.println("Eres mayor de edad");
		} else {
			System.out.println("Eres menor de edad");
		}

	}
	
	public static boolean esMayorEdad(int edad) {
		
		boolean mayorEdad = false;
		
		if (edad >= 18) {
			mayorEdad = true;
		}
		
		return mayorEdad;
	}

}
