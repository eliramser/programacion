/*
 * Objetivo: Calcular la media de los numeros en el array.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 23/10/2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		final int NUM_ENTEROS = 20;
		
		int[] numeros;
		numeros = new int[NUM_ENTEROS];
		
		for (int i=0; i< numeros.length; i++) { //Pedir y almacenar valores.
			System.out.println("Dame un valor: ");
			numeros[i] = teclado.nextInt();
		}
		
		int sumaPositivos = 0;
		int sumaNegativos = 0;
		
		for (int i=0; i< numeros.length; i++) {
			
			if (numeros[i] > 0) {
				sumaPositivos = sumaPositivos + numeros[i];
			} else if (numeros[i] < 0) {
				
				sumaNegativos = sumaNegativos + numeros[i];
			}

		}
		

	}

}
