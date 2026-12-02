package ejercicio2;

/*
 * Objetivo: Pedir los datos de un equipo de fútbol y mostrarlos en pantalla, 
 * con asteriscos a ambos lados.
 * Autor:  Elisabeth Ramos Serón 
 * Fecha: 28 de septiembre de 2026
 */

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		String nombre;
		short añoFundacion;
		String nombreEstadio;
		String nombreCapitan;
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame el nombre del equipo: ");
		nombre = teclado.nextLine();
		
		System.out.println("Dame el año de fundacion del equipo:");
		añoFundacion = teclado.nextShort();
		teclado.nextLine();
		
		System.out.println("Dame el nombre del estadio: ");
		nombreEstadio = teclado.nextLine();
		
		System.out.println("Dame el nombre del capitan: ");
		nombreCapitan = teclado.nextLine();
		
		System.out.println("*********************************");
		System.out.println("*****" + "Nombre del Equipo:" + nombre + "****");
		System.out.println("*****" + "Fundado en:" + añoFundacion + "****");
		System.out.println("*****" + "Estadio: " + nombreEstadio + "****");
		System.out.println("*****" + "Capitán: " + nombreCapitan + "****");

	}

}
