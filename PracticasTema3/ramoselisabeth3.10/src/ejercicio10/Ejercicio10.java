/*
 * Objetivo: Calculos de alturas 
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 06/11/2026
 */

package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int valorN;
		double alturas[];
		
		double alturaMedia = 0.0;
		double alturaMaxima = 0.0;
		double alturaMinima =0.0;
		
		System.out.println("Dame un valor: ");
		valorN = teclado.nextInt();
		
		alturas = new double[valorN];
		
		
		for (int i = 0; i<alturas.length; i++) { //Añade valores al array
			
			System.out.println("Dime una altura en metros: ");
			alturas[i] = teclado.nextDouble();
		
		}
		
		int contadorPorEncima =0;
		int contadorPorDebajo =0;
		
		for (int i = 0; i<alturas.length; i++) { //Calculos de alturas
			
			alturaMedia = alturaMedia + alturas[i];
			
			if (alturas[i] > alturaMaxima) {
				alturaMaxima = alturas[i];
			} else {
				alturaMinima = alturas[i];
			}
			
			//if (altura)
			
			System.out.println("En la posición " + i + " la altura es " + alturas[i]);
			
		}
		
		System.out.println("La altura media es: " + alturaMedia/valorN);
		System.out.println(alturaMaxima + " " + alturaMinima);
		
		
		

	}

}
