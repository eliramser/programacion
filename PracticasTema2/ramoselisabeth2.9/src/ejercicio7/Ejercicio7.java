/*
 * Objetivo: Leer 100 numeor no nulos y mostrar por pantalla cuanto positivos y negativos hay.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 19/10/2026
 */


package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		int contadorPositivos= 0;
		int contadorNegativos = 0;
		int contadorNumeros = 0;
		
		do {
			System.out.println("Dame un numero: ");
			numero = teclado.nextInt();
			contadorNumeros++;
			
			if (numero == 0) { 
				contadorNumeros = contadorNumeros - 1;
				System.out.println("No se admiten 0. Vuelva a introducir un numero.");
			}
			
			if ( numero < 0) { 
				contadorNegativos++;
			} else if (numero > 0) {
				contadorPositivos ++;
			}
			
		}while(contadorNumeros < 100);
		
		System.out.println("Hay " + contadorNegativos + " negativos. Y " +  contadorPositivos + " positivos");

	}

}
