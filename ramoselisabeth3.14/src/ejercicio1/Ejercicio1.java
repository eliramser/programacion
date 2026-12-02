/*
 * Objetivo: Multiplicación de dos numeros
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 18/11/2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		double numero1, numero2;
		
		System.out.println("Dame un numero: ");
		numero1 = teclado.nextDouble();
		
		System.out.println("Dame un numero: ");
		numero2 = teclado.nextDouble();
		
		System.out.println("La multiplicacion de ambos numeros es: " + multiplicar(numero1,numero2));
		
	}
	
	public static double multiplicar(double numero1, double numero2) {
		
		double multiplicacion;
		multiplicacion = numero1 * numero2;
		
		return multiplicacion;
	}
	
	

}
