/*
 * Objetivo: Pedir al usuario el nombre, apellido y gastos del supermercado. 
 * Calcular la media de la suma de los gastos y ver si es superior a la 300, para notificar  un descuento de 50€.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 07/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		String nombre;
		String apellido;
		float importe1;
		float importe2;
		float importe3;
		float importe4;
		float sumaImporte;
		
		System.out.println("Dame tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.println("Dame tu apellido: ");
		apellido = teclado.nextLine();
		
		System.out.println("Dime el primer importe: ");
		importe1 = teclado.nextFloat();
		
		System.out.println("Dime el segundo importe: ");
		importe2 = teclado.nextFloat();
		
		System.out.println("Dime el tercer importe: ");
		importe3 = teclado.nextFloat();
		
		System.out.println("Dime el cuarto importe: ");
		importe4 = teclado.nextFloat();
		
		sumaImporte = importe1 + importe2 + importe3  + importe4;
		float mediaSuma;
		mediaSuma = sumaImporte/4;
		
		if (sumaImporte >= 300) {
			System.out.println("Nombre: " + nombre + "\nApellidos: " + apellido + "\nImporte Gastado1: "+
					importe1 + "\nImporte Gastado2: " + importe2 + "\nImporte Gastado3: " + importe3  + 
					"\nImporte Gastado4: " + importe4 + "\n" + "\nImporte Medio: " + mediaSuma + 
					"\n" + "\nSus compras han alcanzado los 300 euros este mes. Ha obtenido un vale de descuento de 50€");
		}else {
			System.out.println("Nombre: " + nombre + "\nApellidos: " + apellido + "\nImporte Gastado1: "+
						importe1 + "\nImporte Gastado2: " + importe2 + "\nImporte Gastado3: " + importe3  + 
						"\nImporte Gastado4: " + importe4 + "\n" + "\nImporte Medio: " + mediaSuma + 
						"\n" + "\nLo sentimos pero sus compras no han alcanzado los 300 euros este mes. Por lo tanto no dispone del descuento.");
			

		}

	}
}
