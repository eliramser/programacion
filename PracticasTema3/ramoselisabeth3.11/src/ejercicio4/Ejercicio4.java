/*
 * Objetivo: Almacenar la nota de 4 alumnos y mostrar la minima, maxima y media de cada alumno.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 09/11/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		final int NUM_ALUMNOS = 4; //filas
		final int NUM_MATERIAS = 5; //columnas
		double nota;
		
		Scanner teclado = new Scanner(System.in);
		
		double notas[][] = new double [NUM_ALUMNOS][NUM_MATERIAS];
		
		
		//Asignamos las notas.
		for (int alumno = 0; alumno<notas.length; alumno++ ) {
			
			for (int materias = 0; materias<notas[alumno].length; materias++) {
				System.out.println("Dame tu primera nota: ");
				nota = teclado.nextDouble();
				
				 notas[alumno][materias] = nota;
				 
			}
		}
		
		//Mostramos las notas de cada alumno
		
		for (int alumno = 0; alumno<NUM_ALUMNOS; alumno++ ) {
			System.out.print("Alumno " + alumno + ": ");
			for (int materias = 0; materias<NUM_MATERIAS; materias++) {
				 
				 System.out.print(notas[alumno][materias] + "   ");
			}
			System.out.println();
		}
		
		System.out.println("\n");
		
		//Calculamos nota maxima
	
		for (int alumno = 0; alumno<NUM_ALUMNOS; alumno++ ) { //recorre la fila
			double notaMaxima = notas[alumno][NUM_MATERIAS];

			for (int materias = 0; materias<NUM_MATERIAS; materias++) { //recorre la columna
				if ((notas[alumno][materias]) > notaMaxima) {
					notaMaxima = notas[alumno][materias];
				}
				
				 
			}
			System.out.println("La nota maxima del alumno " + alumno + " es: " + notaMaxima);
			//System.out.println("La media del alumno " + alumno + " es: " + media);
		}
		
		System.out.println("\n");
		
		//Calculamos nota minima
		
		
		//double notaMinima;
		for (int alumno = 0; alumno < NUM_ALUMNOS; alumno++) {
			double notaMinima = notas[alumno][0];

			for (int materias = 0; materias < NUM_MATERIAS; materias++) {
				

				if ((notas[alumno][materias]) < notaMinima) {
					notaMinima = notas[alumno][materias];
				}

			}
			System.out.println("La nota minima del alumno " + alumno + " es: " + notaMinima);
		}

		System.out.println("\n");
		
		//Calculamos media de cada alumno 
		
		double media;
		for (int alumno = 0; alumno < NUM_ALUMNOS; alumno++) { 

			double suma = 0;
			for (int materias = 0; materias < NUM_MATERIAS; materias++) { 
				suma = suma + notas[alumno][materias];

			}
			media = (double) suma / NUM_MATERIAS;
			System.out.println("La media del alumno " + alumno + " es: " + media);
		}

		System.out.println("\n");
		

	}

}
