/*
 * Objetivo: Solicitar al usuario la edad y, si es mayor de 18, se pedira el nombre y apellido. 
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 07/10/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		byte edad;
		String nombre;
		String apellido;
		
		System.out.println("Dame tu edad: ");
		edad = teclado.nextByte();
		teclado.nextLine();
		
		if (edad >= 18) {
			System.out.println("Dame tu nombre: ");
			nombre = teclado.nextLine();
			System.out.println("Dame tu apellido: ");
			apellido = teclado.nextLine();
			
			System.out.println("Nombre: " + nombre + "\nApellidos: " + apellido + "\nEdad: " + edad + "\n" + "\nUsted ha sido admitido");
		} else {
			System.out.println("No tienes la edad requerida para realizar estos estudios");
		}
		
	}

}
