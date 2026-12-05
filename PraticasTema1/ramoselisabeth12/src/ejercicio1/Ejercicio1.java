/*
 * Objetivo: Se solicitarán una serie de datos, haciendo uso de las correspondientes variables, 
 * y después se mostrara cada dato en una  línea.
 * Autor: Elisabeth Ramos Serón
 * Fecha: 28 de septiembre de 2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		String nombre;
		String apellidos;
		String direccion;
		byte edad;
		float altura;
		float peso;
		
		Scanner teclado =  new Scanner(System.in);
		
		//Pedimos los datos:
		System.out.println("Dame un nombre: ");
		nombre = teclado.nextLine();
		
		System.out.println("Dame tus apellidos: ");
		apellidos = teclado.nextLine();
		
		System.out.println("Dame tu edad");
		edad = teclado.nextByte();
		teclado.nextLine(); //Con esta función, eliminamos el espacio del buffer.
		//Esto pasa cada vez que queremos pedir un String despues de un numero. 
		
		System.out.println("Dame tu dirección: ");
		direccion = teclado.nextLine();
		
		System.out.println("Dame tu altura: ");
		altura = teclado.nextFloat();
		
		System.out.println("Dame tu peso: ");
		peso = teclado.nextFloat();
		
		//Mostramos los datos:
		System.out.println("Tu nombre es: " + nombre);
		System.out.println("Tus apellidos son: "+ apellidos);
		System.out.println("Tu edad es: " + edad + "años");
		System.out.println("Tu direccion es: " + direccion);
		System.out.println("Tu altura es: " + altura + "cm");
		System.out.println("Tu peso es: " + peso + "kg");
		
		
		

	}

}
