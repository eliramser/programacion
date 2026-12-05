/*
 * Objetivo: solicitar una nota y devolverlo en letras.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 09/10/2026
 */


package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		
		int notaAcademica;
		String calificacion = "";
		
		System.out.println("Dame tu nota academica, en numero entero: ");
		notaAcademica = teclado.nextInt();
		
		switch (notaAcademica) { 
		
		case 0:
		case 1:
		case 2:
		case 3:
		case 4:
			calificacion = "INSUFICIENTE";
			break;
		case 5:
			calificacion = "APROBADO";
			break;
		case 6:
			calificacion = "BIEN";
			break;
		case 7:
		case 8:
			calificacion = "NOTABLE";
			break;
		case 9:
			calificacion = "SOBRESALIENTE";
		case 10:
			calificacion = "MATRICULA DE HONOR";
			break;
			
		default:
			calificacion = "LA NOTA ACADEMICA INDICADA ES INCORRECTA";
			
		}
		
		System.out.println("Tu nota " + notaAcademica + " equivale a: " + calificacion);
		


	}

}
