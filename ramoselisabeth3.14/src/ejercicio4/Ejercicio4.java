/*
 * Objetivo: Decir si es negativo, positivo o cero
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 18/11/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		
		System.out.println("Dime un numero: ");
		numero = teclado.nextInt();
		
		if (dimeSigno(numero) == 1) {
			System.out.println("El numero es positivo");
		} else if ( dimeSigno(numero) == 0) {
			System.out.println("El numero es igual a 0");
		} else {
			System.out.println("El numero es negativo");
		}
	}
	
	public static int dimeSigno(int numero) {
		
		int signo;
		
		if (numero >0) {
			signo = 1;
		} else if(numero == 0) {
			signo = 0;
		} else {
			signo = -1;
		}
		
		return signo;
	}

}
