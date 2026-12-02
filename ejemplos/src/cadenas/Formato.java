/*
 * Objetibo
 */

package cadenas;

import java.util.Scanner;

public class Formato {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame el numerador: ");
		int numerador = teclado.nextInt();
		
		System.out.println("Dame el denominador: ");
		int denominador = teclado.nextInt();
		
		double resultado = (double)numerador/denominador;
		
		System.out.printf("El resultado de dividir %d entre %d es %5.2f", numerador, denominador, resultado);
		
		
		

	}

}
