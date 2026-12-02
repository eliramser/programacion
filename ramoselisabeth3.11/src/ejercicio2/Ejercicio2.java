/*
 * Objetivo: Crear una matriz de 10x10 con los valores de la tabla de multiplicar del 1 al 10
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 09/11/2026
 */


package ejercicio2;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		final int COLUMNA = 10;
		final int FILA = 10;

		int matriz[][] = new int[COLUMNA][FILA];

		//Asignamos los numeros
		for (int i = 0 ; i <matriz.length ; i++) { //fila

			for (int k = 0; k < matriz[i].length; k++) { //columna
					matriz[i][k] = (i+1) * (k+1);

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
