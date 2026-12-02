/*
 * Objetivo: Crear una matriz NxM y mostrar cuanto valores son mayores de 0, cuantos menores y cuantos iguales a 0.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 09/11/2026 
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numeroN; //fila
		int numeroM; //columna
		
		System.out.println("Dime un valor: ");
		numeroN = teclado.nextInt();
		numeroM = teclado.nextInt();

		int matriz[][] = new int[numeroN][numeroM];

		//Asignamos los numeros
		for (int i = 0 ; i <matriz.length ; i++) { //fila
			
			for (int k = 0; k < matriz[i].length; k++) { //columna
				int valores;
				System.out.println("Dime un valor: ");
				valores = teclado.nextInt();
				matriz[i][k] = valores;
			}
		}
		
		int contadorCeros = 0;
		int contadorMayor = 0;
		int contadorMenor = 0;
		
		// Mostramos la matriz
		for (int i = 0; i < matriz.length; i++) {
			
			//System.out.print("En la posición: " + i + ": ");
			
			for (int k = 0; k < matriz.length; k++) {
				if (matriz[i][k] > 0) {
					contadorMayor++;
				} else if(matriz[i][k] < 0) {
					contadorMenor++;
				} else {
					contadorCeros++;
				}
				//System.out.print(matriz[i][k] + "   ");
			}
			System.out.println();
		}
		
		System.out.println("Hay " + contadorMayor + " numeros mayores que 0, " + contadorMenor + 
				" numeros menores que 0, y " + contadorCeros + " iguales que 0.");
	
		
		
	}
}
