/*
 * Objetivo: Pedir numeros hasta que se introduzca un 0. Mostrar por pantalla cuantos neagtivos y cuantos positivos.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 19/10/2026
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		int contadorPositivos = 0;
		int contadorNegativos = 0;
		
	
		
		do {
			System.out.println("Dame un numero: ");
			numero = teclado.nextInt();
			
			if (numero < 0) {
				contadorNegativos++;
			} else if (numero > 0) {
				contadorPositivos++;
				
			}
			
			
		}while (numero !=0);
		
		if (contadorNegativos > 0) {
			System.out.println("Ha habido: " + contadorNegativos + " numeros negativos y " + contadorPositivos + " numeros positivos.");
			
		} else {
			System.out.println("No ha habido numeros negativos. Positivos hay: " + contadorPositivos + " numeros positivos.");
			
		}
		
	}

}
