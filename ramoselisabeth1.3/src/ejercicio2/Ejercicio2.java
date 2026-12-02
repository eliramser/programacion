/*
 * Objetivo: Pedir al usuario una cantidad en euros y pesatas, y despues pasar ese dato a la otra unidad.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 30 de octubre de 2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		final float PESETAS = 166.386f;
		float euros;
		float pesetas;
		float conversionPesetas;
		float conversionEuros;
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dime una cantidad en euros: ");
		euros = teclado.nextFloat();
		
		conversionPesetas = euros * PESETAS;
		
		System.out.println("La conversión de " + euros + "€ en pesetas es: " + conversionPesetas + "pts");
		
		System.out.println("Dame una cantidad en pesetas");
		pesetas = teclado.nextFloat();
		
		conversionEuros = pesetas / PESETAS ;
		
		System.out.println("La conversión de " + pesetas + " pts en euros: " + conversionEuros + "€");
		

	}

}
