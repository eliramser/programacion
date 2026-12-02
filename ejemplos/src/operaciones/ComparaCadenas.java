/*
 * Objetivo: adivina una palabra
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 09/10/2026
 */

package operaciones;

import java.util.Scanner;

public class ComparaCadenas {

	public static void main(String[] args) {
		
		final String PALABRA = "rojo";
		String cadena;
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Intenta adivinar mi palabra: ");
		cadena = teclado.nextLine();
		
		if (cadena.equalsIgnoreCase(PALABRA)) { //PARA COMPROBAR SI LA CADENA PALABRA CONTIENE LO MISMO QUE LA QUE HA PUESTO EL USUARIO 
			System.out.println("Adivinada!!!!");
			
		} else {
			
			System.out.println("Esa no era la palabra :( ");
		}

	}

}
