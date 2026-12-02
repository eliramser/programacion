/*
 * Objetivo: Mostrar tabla de multiplicar de un numero
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 19/11/2026
 */

package ejercicio11;

import java.util.Scanner;

public class Ejercicio11 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		
		System.out.println("Dime un numero: ");
		numero = teclado.nextInt();
		tablaDeMultiplicar(numero);

	}
	
	public static void tablaDeMultiplicar(int numero) {
		
		int multiplicacion;
		
		for (int i = 1; i <=10; i++) {
			multiplicacion = numero*i;
			System.out.println(i + "x" + numero + "=" + multiplicacion);
		}
		

	}

}
