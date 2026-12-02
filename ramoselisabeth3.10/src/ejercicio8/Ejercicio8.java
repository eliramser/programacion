/*
 * Objetivo: Crear un array con 100 valores aleatorios  y mostrar cuantos son iguales o superiores
 * Nombre: Elisabeth Ramos Seron
 * Fecha: 04/11/2026
 * Crea un programa que cree un array con 100 números reales aleatorios entre 0.0 y 1.0,
utilizando Math.random(), y luego le pida al usuario un valor real R. Por último, mostrará
cuántos valores del array son igual o superiores a R.
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		double cadena[];
		cadena=  new double[100];
		
		for (int i =0; i<cadena.length; i++) { //Añadir los valores al vector   
			cadena[i] = Math.random(); 
		}
		
		for (int i =0; i<cadena.length; i++) { //Mostrar los valores 
			System.out.println("En la posición " + i + " la edad es " + cadena[i]);
		}
		
		double valorUsuario;
		int contadorIgual = 0;
		int contadorMayor = 0;
		
		System.out.println("Dame un valor: ");
		valorUsuario = teclado.nextDouble();
		
		for (int i =0; i<cadena.length; i++) {
			
			if (valorUsuario < cadena[i] ) {
				contadorMayor++;
			} else if (valorUsuario == cadena[i]) {
				contadorIgual++;
			}
			
		}
		
		System.out.println("Hay " + contadorMayor + " numeros mayores que " + valorUsuario);
		System.out.println("Hay " + contadorIgual + " numeros iguales a " + valorUsuario);

	}

}
