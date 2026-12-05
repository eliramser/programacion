/*
 * Objetivo: probar peticion de datos al usuario 
 * Autor: Elisabeth Ramos Serón 
 * Fecha: 23 de Septiembre de 2026
 */

package pedirDatos;

import java.util.Scanner;

public class PeticionDeDatos {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int edad;
		System.out.println("Dame tu edad");
		edad = teclado.nextInt();
		System.out.println("Tu edad es: " + edad);
		
	}

}
