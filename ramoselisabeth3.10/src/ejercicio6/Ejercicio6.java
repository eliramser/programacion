/*
 * Objetivo: Crear un array con tamaño N, donde escriba M en todas las posiciones
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 04/11/2026
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numeroN; //Tamaño del array
		int numeroM; //Posiciones del array
		
		int vector[];
		
		System.out.println("Dime un valor para el tamaño del array: ");
		numeroN = teclado.nextInt();
		
		System.out.println("Dime un valor entero: ");
		numeroM = teclado.nextInt();
		
		vector = new int[numeroN];
		
		//Añadir los valores al vector 
		for (int i=0; i<vector.length; i++) {
			vector[i] = numeroM;
		}
		
		//Mostrar el vector
		for (int i=0; i<vector.length; i++) {
			System.out.println("En la posición " + i + " el valor es: " + vector[i]);
		}
		
		

	}

}
