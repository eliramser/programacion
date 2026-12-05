/*
 * Objetivo: pedir numero inicial, pedir final, calcular multiplos de 3 entre el inicial y final
 * Nombre: Elisabetth Ramos Serón 
 * Fecha: 08/10/2026
 */

package bucles;

import java.util.Scanner;

public class MultiplosDeTres {

	public static void main(String[] args) {
		
		int numeroInicio, numeroFinal;
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame el numero de inicio: ");
		numeroInicio = teclado.nextInt();
		
		System.out.println("Dame el numero final: ");
		numeroFinal = teclado.nextInt();
		
		for (int i=numeroInicio; i<=numeroFinal; i++ ) { //for (inicialización ; condición ; incremento)
			
			if (i%3 == 0) {
				System.out.print(i + " ");
			}
			
		}
		
		

	}

}
