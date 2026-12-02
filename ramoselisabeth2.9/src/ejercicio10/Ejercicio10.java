/*
 * Objetivo: leer una secuencia de notas hasta el valor -1 y decir si se ha introducido algun 10.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 22/10/2026
 */
package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int notas;
		int contadorDiez =0;
		System.out.println("Dame una nota del 0  al 10: ");
		notas = teclado.nextInt();
	
		while (notas != -1) {
			
			if (notas < 0 || notas > 10) { //Comprobar antes de mostrar por pantalla
				System.out.println("La nota no es valida. Tiene que ser entre 0 y 10. Vuelve a introducir otra nota");
			}
			
			if (notas == 10) {
				contadorDiez++;
			}
			
			System.out.println("Dame una nota del 0  al 10: ");
			notas = teclado.nextInt();
			
		}

		
		if (contadorDiez > 0) {
			System.out.println("Se ha introducido un 10");
		}
	}

}
