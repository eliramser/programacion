/*
 * Objetivo: sumatorio de 1 a N, producto de 1 a N, y valor intermedio
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 18/11/2026
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		System.out.println("Dime un numero entero: ");
		numero = teclado.nextInt();
		
		System.out.println("La suma de 1 a " + numero + " es: " + suma1aN(numero));
		System.out.println("El producto desde 1 hasta " + numero + " es: " + producto1aN(numero));
		System.out.println("El valor intermedio entre 1 y " + numero + " es: " + intermedio1aN(numero));

	}
	
	public static int suma1aN(int numero) {
		
		int suma = 0;
		
		for (int i = 1; i<= numero; i++){
			suma = suma + i;
		}
		
		return suma;
	}
	
	public static int producto1aN(int numero) {
		
		int producto = 1;
		
		for (int i = 1; i<= numero; i++){
			producto = producto * i;
		}
		
		return producto;
	}
	
public static double intermedio1aN(int numero) {
		
		double intermedio = 0;
		
		for (int i = 1; i<= numero; i++){
			if (i == (numero/2)) {
				intermedio = i;
			}
		}
		
		return intermedio;
	}
	

}
