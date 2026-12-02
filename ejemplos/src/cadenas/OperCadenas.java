/*
 * Objetivo: operaciones con cadenas
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 04/11/2026
 */

package cadenas;

import java.util.Scanner;

public class OperCadenas {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String cadena;
		/*
		do {
			
			System.out.println("\nDame una cadena: ");
			cadena = teclado.nextLine();
		
			//Mostrar posiciones pares de esa cadena
			
			if (!cadena.equalsIgnoreCase("fin")) {
				for(int i = 0; i<cadena.length(); i = i+2) {
					System.out.print(cadena.charAt(i) + " ");
		
				}
			}
		
		}while (!cadena.equalsIgnoreCase("fin"));
*/
		
		
		//Obtener una subcadena
		
		System.out.println("\nDame una cadena: ");
		cadena = teclado.nextLine();
		
		System.out.println("Dime una posicion inicial: ");
		int posInicial = teclado.nextInt();
		System.out.println("Dime posicion final: ");
		int posFinal = teclado.nextInt();
		
		String subCadena = cadena.substring(posInicial, posFinal);
		System.out.println("La subcadena es: " + subCadena);
	}

}
