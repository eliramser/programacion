/*
 * Objetivo: Adivinar el numero
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 15/10/2026
 */

package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		int numeroMaximo = 50;
		int numeroElegido;
		int numeroPensado;
		
		
		numeroElegido = (int) (Math.random() * numeroMaximo);
	
		System.out.print("Intenta adivinar el numero. \nDime un numero: ");
		numeroPensado = teclado.nextInt();
		
		while (numeroElegido != numeroPensado ) {
			
			
			
			if (numeroPensado < numeroElegido){
				System.out.print("El numero es mayor. Escribe otro numero mas grande: ");
				numeroPensado = teclado.nextInt();
			} else if(numeroPensado > numeroElegido) {
				System.out.print("El numero es menor. Escribe otro numero mas pequeño:");
				numeroPensado = teclado.nextInt();
				
			} 
				
			
		}
	
		System.out.println("Lo has adivinado!! El número era: " + numeroElegido);
		
		
		


	}

}
