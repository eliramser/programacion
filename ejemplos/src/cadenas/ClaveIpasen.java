/*
 * Objetivo: crear usuario moddle
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 04/11/2026
 */

package cadenas;

import java.util.Scanner;

public class ClaveIpasen {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String nombre;
		String apellido1;
		String apellido2;
		String dni;
		
		System.out.print("Diem tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.print("Dime tu primer apellido: ");
		apellido1 = teclado.nextLine();
		
		System.out.print("Dime tu segundo apellido: ");
		apellido2 = teclado.nextLine();
		
		System.out.print("Dime tu dni: ");
		dni = teclado.nextLine();
		
		String usuario = nombre.charAt(0) + apellido1.substring(0,3) + apellido2.substring(0,3) + dni.substring(5,8);
		System.out.println(usuario.toLowerCase());
	
		
		

	}

}
