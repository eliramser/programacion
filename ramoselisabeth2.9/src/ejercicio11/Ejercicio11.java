/*
 * Objetivo: Suma de pares e impares.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 22/10/2026
 */

package ejercicio11;

public class Ejercicio11 {

	public static void main(String[] args) {
		int sumaPares = 0;
		int sumaImpares = 0;
		
		for (int i =100; i<=200; i++) {
			if (i % 2 == 0) {
				sumaPares = sumaPares + i;
			} else {
				sumaImpares = sumaImpares + i;
			}
		}
		
		System.out.println("La suma de los numero pares es: " + sumaPares + ", y la de los impares: " + sumaImpares);

	}

}
