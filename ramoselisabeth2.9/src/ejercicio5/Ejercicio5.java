/*
 * Objetivo: Calcular el factorial de un numero.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 19/10/2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		int factorial = 1;
		
		System.out.println("Dame un numero: ");
		numero = teclado.nextInt();
		
		
		
		for (int i = 1; i <= numero;  i++) {
			factorial = factorial * i;
			
		}
		System.out.println(factorial);

	}

}
