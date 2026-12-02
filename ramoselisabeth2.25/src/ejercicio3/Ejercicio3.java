/*
 * Objetivo: Escribir el correspondiente dia de la semana segun el numero introducido.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 26/10/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		String diaSemana;
		
		System.out.println("Dime un numero del 1 al 7:");
		numero = teclado.nextInt();
		
		switch (numero) {
		case 1:
			diaSemana = "Lunes";
			System.out.println("El día de la semana es: "  + diaSemana);
			break;
		case 2:
			diaSemana = "Martes";
			System.out.println("El día de la semana es: " + diaSemana);
			break;
		case 3:
			diaSemana = "Miercoles";
			System.out.println("El día de la semana es: " + diaSemana);
			break;
		case 4:
			diaSemana = "Jueves";
			System.out.println("El día de la semana es: " + diaSemana);
			break;
		case 5:
			diaSemana = "Viernes";
			System.out.println("El día de la semana es: " + diaSemana);
			break;
		case 6:
			diaSemana = "Sabado";
			System.out.println("El día de la semana es: " + diaSemana);
			break;
		case 7:
			diaSemana = "Domingo";
			System.out.println("El día de la semana es: " + diaSemana);
			break;
		default: 
			System.out.println("Ese número no es compatible con ningun día de la semana.");
		}
		

	}

}
