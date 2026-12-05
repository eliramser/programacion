/*
 * Objetivo: imprimir los numeros que ponga el usuario 
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 08/10/2026
 */

package bucles;

import java.util.Scanner;

public class BucleFor {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int cantidadNum, numero, suma = 0;
		
		System.out.println("Dime cuantos numeros: ");
		cantidadNum = teclado.nextInt();
		
		for (int i=1; i<=cantidadNum; i++) {
			System.out.println("Dime el número: " + i);
			numero = teclado.nextInt();
			suma = suma + numero;
		}
		System.out.println("La suma es: " + suma);

	}

}
