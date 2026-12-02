/*
 * Objetivo: Pedir 5 precios y aplicarles el 21%
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 18/11/2026
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		double precio;
		
		for (int i =0; i <=5; i++) {
			
			System.out.println("Dame un precio: ");
			precio = teclado.nextDouble();
			System.out.println("El precio con la suma del 21% de IVA es: " + precioConIVA(precio));
			
		}
	}
	
	public static double precioConIVA(double precio) {
		
		double precioConIva = precio +(precio *0.21);
		
		return precioConIva;
	}

}
