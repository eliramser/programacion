/*
 * Objetivo: Recorrer el array y averiguaar el maximo y minimo
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 23/10/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		double[] numeros;
		numeros = new double[10];
		
		
		for (int i=0; i< numeros.length; i++) { //Pedir y almacenar valores.
			System.out.println("Dame un valor: ");
			numeros[i] = teclado.nextDouble();
		}
		
		double maximo = numeros[0];
		double minimo = numeros[0];
		
		for (int i=0; i< numeros.length; i++) {
			maximo =  Math.max(maximo, numeros[i]);
			minimo = Math.min(minimo, numeros[i]);
		}
		
		System.out.println(maximo + " " + minimo);

	}

}
