/*
 * Objetivo: Decir cuantas vocales hay en una frase.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 13/11/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		String frase;
		int contadorA = 0;
		int contadorE = 0;
		int contadorI = 0;
		int contadorO = 0;
		int contadorU = 0;
		
		System.out.println("Dame una frase: ");
		frase = teclado.nextLine();
		
		for (int i = 0; i<frase.length(); i++) {
			
			if (frase.charAt(i).equalsIgnoreCase(i))  {
				
			}
			
		}

	}

}
