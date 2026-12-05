/*
 * Objetivo: Crear un enumerado con valores, y cuatro variables. 
 * Asignamos a cada uno un valor dentro de los valores del enumerado y 
 * mostramos por pantalla cada una de las variables.
 * Nombre: ELIsabeth Ramos Serón 
 * Fecha: 30 de septiembre de 2026
 */

package ejercicio4;

public class Ejercicio4 {
	public enum Tamanyo {PEQUEÑA, MEDIANA, GRANDE, EXTRAGRANDE};

	public static void main(String[] args) {
		Tamanyo pelota1 = Tamanyo.GRANDE;
		Tamanyo pelota2 = Tamanyo.PEQUEÑA;
		Tamanyo pelota3 = Tamanyo.EXTRAGRANDE;
		Tamanyo pelota4 = Tamanyo.MEDIANA;
		
		System.out.println("El tamaño de la pelota uno es: " + pelota1 );
		System.out.println("El tamaño de la pelota dos es: " + pelota2);
		System.out.println("El tamaño de la pelota tres es: " + pelota3);
		System.out.println("El tamaño de la pelota cuatro es: " + pelota4);
	

	}

}
