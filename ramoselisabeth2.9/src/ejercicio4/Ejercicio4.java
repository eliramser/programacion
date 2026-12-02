/*
 * Objetivo: mostrar por pantalla del 1 hasta el N.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 19/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		int numero;
		
		System.out.println("Dame un numero: ");
		numero = teclado.nextInt();
		
		for (int i = 1; i<=numero; i++) {
			System.out.println(i);
		}
	


	}

}
