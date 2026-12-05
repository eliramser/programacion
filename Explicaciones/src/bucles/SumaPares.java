/*
 * Objetivo: pedir numeros hasta que sea negativo. Realizar suma de pares
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 07/10/2026
 */

package bucles;

import java.util.Scanner;

public class SumaPares {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero, sumaPares = 0;
		
		
		do {
			System.out.println("Dame un numero: ");
			numero = teclado.nextInt();
			if (numero > 0 && numero %2 == 0) {
				sumaPares = sumaPares + numero;
			}
			

		}while (numero > 0);
		
		System.out.println(sumaPares);
	}

}
