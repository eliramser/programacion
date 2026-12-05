/*
 * Objetivo: Crear un usuario con las tres primeras letras del nombre y apellidos.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 13/11/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String nombre, apellido1, apellido2;
		
		System.out.println("Dame tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.println("Dame tu primer apellido: ");
		apellido1 = teclado.nextLine();
		
		System.out.println("Dame tus segundo apellido: ");
		apellido2 = teclado.nextLine();
		
		String usuario = nombre.substring(0,3) + apellido1.substring(0,3) + apellido2.substring(0,3);
		System.out.println(usuario.toUpperCase()); 
	}

}
