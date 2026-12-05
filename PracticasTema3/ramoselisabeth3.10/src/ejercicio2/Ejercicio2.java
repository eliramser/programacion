/*
 * Objetivo: Pedir numeros al usuario, almacenarlos en un array y mostrar la suma de estos.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 23/10/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int[] numeros;
		numeros = new int[10];
		int sumaNumeros =0;
		
		for (int i=0; i< numeros.length; i++) { //Pedir y almacenar valores.
			System.out.println("Dame un valor: ");
			numeros[i] = teclado.nextInt();
		}
		
		for (int i=0; i< numeros.length; i++) {
			sumaNumeros = sumaNumeros + numeros[i];
		}
		
		System.out.println(sumaNumeros);

	}

}
