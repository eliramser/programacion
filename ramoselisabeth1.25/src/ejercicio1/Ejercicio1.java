/*
 * Objetivo: Escribir un programa que pregunte tu nombre y imprima por pantalla 'Hola' y el nombre.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 05/10/26
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		
		String nombre;
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.println("Hola " + nombre);

	}

}
