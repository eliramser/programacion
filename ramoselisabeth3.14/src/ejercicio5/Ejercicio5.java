/*
 * Objetivo: Pasar de millas a kilometros
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 18/11/2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int millas;
		
		System.out.println("Dime un numero en millas");
		millas = teclado.nextInt();
		
		System.out.println("El valor de " + millas + "en kilometros es: " + millas_a_kilometros(millas) + "km");
	}
	
	public static double millas_a_kilometros(int millas) {
		
		//1 milla son 1,60934 km
		
		double kilometros = (millas * 1.60934);
		
		return kilometros;
	}

}
