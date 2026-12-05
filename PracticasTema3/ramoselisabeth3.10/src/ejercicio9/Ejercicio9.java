/*
 * Objetivo: Crear un array de numeros enteros y pedir valores al usuario para ver a que posicio pertenece del array
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 05/11/2026
 */

package ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int cadena[];
		cadena=  new int[100];
		
		for (int i =0; i<cadena.length; i++) { //Añadir los valores al vector   
			cadena[i] = (int) (1 + Math.random() * 10); 
		}
		
		for (int i =0; i<cadena.length; i++) { //Mostrar los valores 
			System.out.println("En la posición " + i + " la edad es " + cadena[i]);
		}
		
		int valorN;
		
		do {
			System.out.println("Dame un valor (entre 1 y 10): ");
			valorN = teclado.nextInt();
		} while(valorN < 1 && valorN <10);
		
		
		for (int i =0; i<cadena.length; i++) { //Comprobar que número del array es igual al numero introducido
			
			if (cadena[i] == valorN) {
				System.out.println("En la posición " + i + ", el número coincide con " + valorN + " (" + cadena[i] + ")" );
			}
		
			
		}
		


	}

}
