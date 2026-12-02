/*
 * Objetivo: Pedir un día de la semana y ver que toca ese día.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 26/10/2026
 */


package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	
	public enum Horario {BD, SI, LM};

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		String dia;
		
		
		System.out.println("Dime un día de la semana entre Lunes y Viernes");
		dia = teclado.nextLine();
		
		switch(dia.toUpperCase()){
		
		case "LUNES":
			Horario clase1 = Horario.BD;
			System.out.println("A primera hora toca: " + clase1);
			break;
		case "MARTES":
			Horario clase2 = Horario.SI;
			System.out.println("A primera hora toca: " + clase2);
			break;
		case "MIERCOLES":
			Horario clase3 = Horario.BD;
			System.out.println("A primera hora toca: " + clase3);
			break;
		case "JUEVES":
			Horario clase4 = Horario.SI;
			System.out.println("A primera hora toca: " + clase4);
			break;
		case "VIERNES":
			Horario clase5 = Horario.LM;
			System.out.println("A primera hora toca: " + clase5);
			break;
			
		default:
			System.out.println("El día introduccido no es valido.");
			
		}
		

		
	

	}

}
