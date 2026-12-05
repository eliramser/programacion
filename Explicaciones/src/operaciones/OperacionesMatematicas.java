/*
 * Objetivo: pedir un numero al usario y calcular la raiz cuadrada
 * autor:Elisabeth Ramos seron 
 * Fecha: 26 de septiembre de 2026
 */

package operaciones;

import java.util.Scanner;

public class OperacionesMatematicas {

	public static void main(String[] args) {
		float numero;
	
		
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Dame un numero:");
		numero = teclado.nextFloat();
		
		numero = (float) Math.sqrt(numero);
		
		System.out.println(numero);

	}

}
