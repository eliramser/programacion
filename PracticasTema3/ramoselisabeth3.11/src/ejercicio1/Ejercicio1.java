/*
 * Objetivo: Crear una matriz de tamaño 5x5
 * Nombre:  Elisabeth Ramos Serón 
 * Fecha: 09/11/2026
 */

package ejercicio1;

public class Ejercicio1 {

	public static void main(String[] args) {

		final int COLUMNA = 5;
		final int FILA = 5;
		int contadorNumeros =1;

		int matriz[][] = new int[COLUMNA][FILA];

		//Asignamos los numeros
		for (int i = 0 ; i <matriz.length ; i++) {

			for (int k = 0; k < matriz[i].length; k++) {
					matriz[i][k] = contadorNumeros++;

			}
		}
		
		// Mostramos la matriz

		for (int i = 0; i < matriz.length; i++) {
			
			System.out.print("En la posición: " + i + ": ");
			for (int k = 0; k < matriz.length; k++) {

				System.out.print(matriz[i][k] + "   ");
			}
			System.out.println();
		}

	}

}
