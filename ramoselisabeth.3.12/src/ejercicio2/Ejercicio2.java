/*
 * Objetivo: decir si una cadena es igual a otra.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 13/11/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		String cadena1;
		String cadena2;
		
		System.out.println("Dame una frase: ");
		cadena1 = teclado.nextLine();
		
		System.out.println("Dame una frase: ");
		cadena2 = teclado.nextLine();
		
		if (cadena1.equals(cadena2)) {
			System.out.println("Son exactamente iguales");
		} else if (cadena1.equalsIgnoreCase(cadena2)) {
			System.out.println("Son iguales si ignoramos mayusculas y minusculas");
		} else {
			System.out.println("No son iguales");
		}
	}

}
