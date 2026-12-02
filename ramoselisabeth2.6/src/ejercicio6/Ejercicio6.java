/*
 * Objetivo: Modificar el ejercicio anterior para indicar cuando la nota es incorrecta y añadir matricula de honor. 
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 08/10/2026
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String nombre;
		String apellidos;
		String cicloFormativo;
		int notaAcademica;
		String calificacion = "";
		
		System.out.println("Dame tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.println("Dame tus apellidos: ");
		apellidos = teclado.nextLine();
		
		System.out.println("Dime tu ciclo formativo: ");
		cicloFormativo = teclado.nextLine();
		
		System.out.println("Dame tu nota academica, en numero entero: ");
		notaAcademica = teclado.nextInt();
		
		switch (notaAcademica) { 
		
		case 0:
		case 1:
		case 2:
		case 3:
		case 4:
			calificacion = "(INSUFICIENTE)";
			break;
		case 5:
			calificacion = "(APROBADO)";
			break;
		case 6:
			calificacion = "(BIEN)";
			break;
		case 7:
		case 8:
			calificacion = "(NOTABLE)";
			break;
		case 9:
			calificacion = "(SOBRESALIENTE)";
		case 10:
			calificacion = "(MATRICULA DE HONOR)";
			break;
			
		default:
			calificacion = "(LA NOTA ACADEMICA INDICADA ES INCORRECTA)";
			
		}
		
		System.out.println("Nombre: " + nombre + "\nApellidos: " + apellidos + 
				"\nCiclo Formativo: " + cicloFormativo  + "\nNota Académica: " + notaAcademica
				+ calificacion);
		

	}

}
