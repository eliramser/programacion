/*
 * Objetivo: Controlar la edad introducida y pedir datos segun la introducida. 
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 16/10/2026
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String nombre;
		String apellidos;
		byte edad;
		int numeroRutas;
		double distanciaRuta;
		
		System.out.println("Dime tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.println("Dime tus apellidos: ");
		apellidos = teclado.nextLine();
		
		System.out.println("Dime tu edad: ");
		edad = teclado.nextByte();
		
		while (edad > 45 || edad <17) { //Edad incorrecta
			
			System.out.print("La edad introducida no es correcta. Debe estar entre 17 y 45 años. \nIntroduce un eda correcta: ");
			edad = teclado.nextByte();
		}
		
		System.out.println("Dime el número de rutas realizadas: ");
		numeroRutas = teclado.nextInt();
		
		System.out.println("Dime la distancia de la última ruta: ");
		distanciaRuta = teclado.nextDouble();
		
		System.out.println("Ahora te pediré la distancia, el numero de participantes y la ciudad, de 5 caminatas.");
		
		double distancia;
		int numeroParticipantes;
		String ciudad = " ";
		double sumaDistancias = 0.0;
		
		double distanciaLarga = 0.0; //
		String ciudadLarga =" ";
		
		
		
		
		for(int i=1; i<=5; i++) { //Pedir los datos de las 5 caminatas
			
			System.out.println("Dime la distancia de la ruta: ");
			distancia = teclado.nextDouble();
			sumaDistancias = sumaDistancias + distancia;
			System.out.println("Dime el numero de participantes de esa ruta: ");
			numeroParticipantes = teclado.nextInt();
			teclado.nextLine();
			System.out.println("Dime el nombre de la ciudad");
			ciudad = teclado.nextLine();
			
			if (distancia > distanciaLarga) { //Comparar la distancia introducida con la acumulada anteriormente.
				distanciaLarga = distancia;
				ciudadLarga = ciudad;
			}
		}
		
		double mediaRutas;
		
		mediaRutas = sumaDistancias / 5;
		
		System.out.println("Nombre: " + nombre + "\nEdad: " + edad + "\nNumero de rutas realizadas: " + numeroRutas + "\n " + "\nDistancia media (5 ultimas rutas): " + mediaRutas +
		"\nDistancia más larga de las ultimas 5 rutas: " + distanciaLarga + "\nCiudad de la ruta más larga: " + ciudadLarga);

	}

}
