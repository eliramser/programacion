/*
 * Objetivo: Calcular el cuadrado de un numero y repetir hasta que se introduzca un valor negativo
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 14/10/2026
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		int numero; 
		int cuadradoNumero;
		
		Scanner teclado = new Scanner(System.in);
		
		
		
		do {
			System.out.println("Introduzca un numero: ");
			numero = teclado.nextInt();
			if (numero > 0) {
				cuadradoNumero = numero * numero;
				System.out.println("El cuadrado de " + numero + " es: " + cuadradoNumero);
			}
			
		} while (numero > 0);
		
		
		
		
		

	}

}
