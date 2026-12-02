/*
 * Objetivo: Calcular los multiplos de 7 y 13 de los numeros N Y M
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 29/10/2026
 */

package ramos;

import java.util.Scanner;

public class Elisabeth2 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numeroN;
		int numeroM;
		int calculoMultiplo;
		
		System.out.println("Dame un valor: ");
		numeroN = teclado.nextInt();
		
		System.out.println("Dame un segundo valor: ");
		numeroM = teclado.nextInt();
		
		//Comprobar que numero es mayor y menor
		int numeroMayor;
		int numeroMenor;
		
		if (numeroM > numeroN) {
			numeroMayor = numeroM;
			numeroMenor = numeroN;
		} else {
			numeroMayor = numeroN;
			numeroMenor = numeroM;
		}
		
		//Recorrer ambos numeros
		for (int i = 1; i <= numeroMayor; i++) {
			
			for (int k = 1; k <=numeroMenor; k++) {
				
				if((i%7 == 0) && (i%13 == 0) && (k%7 ==0) && (k%13 ==0)) {
					System.out.println("El numero " + i + " el numero " + k + " son multiplos de 7 y 13");
				}
			}
		}
		
		
		System.out.println();

	}

}
