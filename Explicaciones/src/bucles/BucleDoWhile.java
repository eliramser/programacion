/*
 * Objetivo: Pedir numeros y sumarlos hasta 0.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 07/10/2026
 */

package bucles;

import java.util.Scanner;

public class BucleDoWhile {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero, suma = 0;
		
		do {
			System.out.println("Dame un numero: ");
			numero = teclado.nextInt();
			
			suma = suma + numero;
		}while (numero != 0);
		
		System.out.println("La suma es: " + suma);

	}

}
