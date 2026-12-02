/*
 * Objetivo: Numero mas pequeño
 * Nombre: Elisabeth Ramos Sereon 
 * Fecha: 18/11/2026
 */

package ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero1, numero2, numero3;
		int menor;
		
		System.out.println("Dame tres numeros: ");
		numero1 = teclado.nextInt();
		numero2 = teclado.nextInt();
		numero3 = teclado.nextInt();
		
		menor = numeroMenor(numero1, (numeroMenor(numero2, numero3)));
		
		System.out.println("El numero menor es: " + menor);

	}
	
	public static int numeroMenor(int numero1, int numero2) {
		
		int menor;
		
		if (numero1 < numero2) {
			menor = numero1;
		} else {
			menor = numero2;
		}
		
		
		return menor;
		
	}

}
