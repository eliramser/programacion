/*
 * Objetivo: Calcular la cantidad de un descuento
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 19/11/2026
 */

package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		double cantidadDescuento;
		double cantidadNormal;
		
		System.out.println("Dame el precio sin descuento: ");
		cantidadNormal = teclado.nextDouble();
		
		System.out.println("Dame el precio con el descuento aplicado: ");
		cantidadDescuento = teclado.nextDouble();
		
		System.out.println("El descuento ha sido: " + valorDescuento(cantidadNormal, cantidadDescuento) + "%");

	}
	
	public static double valorDescuento(double precio, double descuento) {
		
		double resultado;
		
		double precioDescuento;
		
		precioDescuento = precio - descuento;
		
		resultado = (precioDescuento / precio) * 100;
		
		return resultado;
		
	}

}
