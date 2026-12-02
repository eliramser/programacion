/*
 * Objetivo: Array de numero naturales entre 50 y 99
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 23/11/2026
 */

package ejercicio15;

public class Ejercicio15 {

	public static void main(String[] args) {
		
		final int TAMANYO = 50;

		int numeros[];
		numeros = new int[TAMANYO];
		
		for (int i =0; i<numeros.length; i++) {//Añadir los valores al vector 
			for (int i = 0;)
			numeros[i] = i;
		}
		
		for (int i=0; i<numeros.length; i++) { //Recorre el vector
			
			System.out.println("En la posición " + i + " la edad es " + numeros[i]); 
		}
		
	}

	
	public static int sumaArray(int[]vector) {
		int suma = 1;
		
		return suma;
		
	}

}
