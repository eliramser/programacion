/*
 * Objetivo: Pedir diez numeros reales y almacenar en un array.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 23/10/2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int[] numeros;
		numeros = new int[10];
		
		for (int i=0; i< numeros.length; i++) { //Pedir y almacenar valores.
			System.out.println("Dame un valor: ");
			numeros[i] = teclado.nextInt();
		}
		
		for (int i=0; i< numeros.length; i++) {
			System.out.println(numeros[i]);
		}
		
		System.out.println();

	}

}
