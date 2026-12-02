/*
 * Objetivo: Traduccir kilometros a millas
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 19/11/2026
 */

package ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		double millas;
		
		System.out.println("Dime un numero en millas");
		millas = teclado.nextDouble();
		
		System.out.println("El valor de " + millas + " en kilometros es: " + millas_a_kilometros(millas) + "km");
	}
	
	public static double millas_a_kilometros(double millas) {
		
		//1 milla son 1,60934 km
		
		double kilometros = (millas * 1.60934);
		
		return kilometros;
	}

}


