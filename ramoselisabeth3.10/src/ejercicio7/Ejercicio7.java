/*
 * Objetivo: crear un array con lo valores entre P y Q
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 04/11/2026
 */

package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numeroP;
		int numeroQ;
		int vectorNumeros[];
		
		System.out.println("Dime un valor: ");
		numeroP = teclado.nextInt();
		
		System.out.println("Dime un valor: ");
		numeroQ = teclado.nextInt();
		
		//Comprobar cual es mas grande
		int numeroMayor=0;
		int numeroMenor=0;
		
		if (numeroP > numeroQ) {
			numeroMayor = numeroP;
			numeroMenor = numeroQ; 
		} else {
			numeroMayor = numeroQ;
			numeroMenor = numeroP;
		}
		
		vectorNumeros = new int [numeroMayor - numeroMenor + 1];
		for (int i = 0; i<=(numeroMayor - numeroMenor); i++) {
			
			vectorNumeros[i] = i + numeroMenor;
			System.out.println("En la posición " + i + " el numero es " + vectorNumeros[i]);
			
		}
		

	}

}
