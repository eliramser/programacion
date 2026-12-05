/*
 * Objetivo: Pedir edad y ver si es mayor de edad o menor
 * Autor: Elisabeth Ramos Serón
 * Fecha: 28 de septiembre de 2026
 */

package operaciones;

import java.util.Scanner;

public class MayorEdad {

	public static void main(String[] args) {
		byte edad;
		String mayorEdad;
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame tu edad: ");
		edad = teclado.nextByte();
		
		mayorEdad = (edad >= 18) ? "sí es mayor de edad" : "no es mayor de edad";
		System.out.println("¿Eres mayor de edad?: " + mayorEdad);

	}

}
