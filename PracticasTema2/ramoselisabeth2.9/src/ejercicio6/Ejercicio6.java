/*
 * Objetivo: Mostrar por pantalla los numeros negativos.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 19/10/2026
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		int contadorNumeros = 0;
		int numero;
		int contadorNegativo = 0;
	
		
		
		do {
			System.out.println("Dame un numero: ");
			numero = teclado.nextInt();
			contadorNumeros++;
			
			if (numero == 0) { //Comprueba si el numero es 0
				contadorNumeros = contadorNumeros - 1;
				System.out.println("No se admiten 0. Vuelva a introducir un numero.");
			}
			
			if ( numero > 0) { //Si hay numeros negativos, se suma el contador
				contadorNegativo++;
			}
			
		}while(contadorNumeros < 100);
		
		
		if (contadorNegativo > 0) {
			System.out.println("Se han detectado numeros negativos.");
		}

	}

}
