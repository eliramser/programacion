/*
 * Objetivo: Mostrar el numero minimo 
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 18/11/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero1, numero2;
		
		System.out.println("Introduce un numero entero: ");
		numero1 = teclado.nextInt();
		
		System.out.println("Introduce un numero entero: ");
		numero2 = teclado.nextInt();
		
		System.out.println("El minimo es: " + minimo(numero1,numero2));

	}
	
	public static int minimo(int numero1, int numero2) {
		
		int numeroMinimo;
		
		if (numero1 < numero2) {
			numeroMinimo = numero1;
		}else {
			numeroMinimo = numero2;
		}
		
		return numeroMinimo;
	}

}
