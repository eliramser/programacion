/*
 * Objetivo: Ver si num1 es mayor que num2, y num1 es igual num2
 * Autor: Elisabeth Ramos Serón 
 * Fecha: 25 de septiembre de 2026
 */

package datosScanner;

import java.util.Scanner;

public class MayorIgual {

	public static void main(String[] args) {
		float num1;
		float num2;
		boolean resultado;
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame un numero:");
		num1 = teclado.nextFloat();
		
		System.out.println("Dame un segundo numero:");
		num2= teclado.nextFloat();
		
		resultado = (num1 > num2) && (num1 == num2);
		
		System.out.println("¿El primer numero es mayor y igual al segundo?:" + resultado);
	}

}
