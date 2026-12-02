/*
 * Objetivo: Pedir 10 numeros y calcular: la media de numeros positivos, media de numeros negativos y la cantidad de ceros
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 14/10/2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new  Scanner(System.in);
		
		double numero;
		
		int contadorPositivos=0, contadorNegativos=0, contadorCeros=0;
		double mediaPositivos, mediaNegativos;
		double sumaPositivos = 0.0, sumaNegativos =0.0;
		
		for (int i=1; i<=10; i++) { // Pedir los 10 numeros
			System.out.println("Introduzca un numero: ");
			numero = teclado.nextDouble();
			
			if (numero>0) { //Verificar que el numero es positivo
				contadorPositivos = contadorPositivos + 1;
				sumaPositivos = sumaPositivos + numero;
			} else if (numero < 0) { //Verificar que el numero es negativo
				contadorNegativos = contadorNegativos + 1;
				sumaNegativos = sumaNegativos + numero;
			} else { //Verificar que el numero es 0
				contadorCeros = contadorCeros + 1;
			}
			
		} 
		
		if (contadorNegativos > 0) {
			mediaNegativos = sumaNegativos / contadorNegativos;
		} else {
			mediaNegativos = 0;
		}
			
		mediaPositivos = sumaPositivos / contadorPositivos;
		//mediaNegativos = sumaNegativos / contadorNegativos;
		
		System.out.println("La media de los numero positivos es: " + mediaPositivos + 
				"\nLa media de los numeros negativos es: " + mediaNegativos + "\nLa cantidad de ceros es: " + contadorCeros);
			
	}

}
