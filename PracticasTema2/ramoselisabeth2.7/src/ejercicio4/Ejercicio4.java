/*
 * Objetivo: Calcular la nota media y redondear ese numero hacia arriba y hacia abajo.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 09/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {

		Scanner teclado = new Scanner(System.in);
		
		double notaMedia =0.0;
		double nota;
		
		//for (inicialización ; condición ; incremento)
		
		for(int i=1; i<=4; i++) { //Pedir los 4 números
			System.out.println("Dame la media de la primera asignatura: " + i);
			nota = teclado.nextDouble();
			notaMedia = notaMedia + nota;
			
		}
		
		notaMedia = notaMedia/4;
		
		System.out.println("La nota media es: " + notaMedia);
		System.out.println("La nota media es: " + Math.ceil(notaMedia)); //Redondea hacia arriba
		System.out.println("La nota media es: " + Math.floor(notaMedia)); //Redondea hacia abajo

	}

}
