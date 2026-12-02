/*
 * Objetivo: Pedir una cadena y mostrar cada palabra por linea
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 12/11/2026
 */ 

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

		String cadena;
		int posicion =0;
		
		System.out.println("Dime una frase: ");
		cadena = teclado.nextLine();
		
		for (int i =0;  i<cadena.length(); i++) {
			if (cadena.charAt(i) == ' ') {
				System.out.println(cadena.substring(posicion, i));
				posicion = i+1;
			} else if (i == cadena.length()-1) {
				System.out.println(cadena.substring(posicion, (i+1)));
			}
		}

	}

}
