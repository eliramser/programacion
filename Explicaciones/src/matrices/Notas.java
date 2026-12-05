/*
 * Objetivo: calcular las notas medias de los alumnos en varias materias.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 23/10/2026
 */

package matrices;

public class Notas {

	public static void main(String[] args) {
		
		final int NUM_ALUMNOS = 10; //filas
		final int NUM_MATERIAS = 6; //columnas
		
		int notas[][] = new int [NUM_ALUMNOS][NUM_MATERIAS];
		
		
		//Asignamos notas aleatorias.
		for (int alumno = 0; alumno<notas.length; alumno++ ) {
			
			for (int materias = 0; materias<notas[alumno].length; materias++) {
				 notas[alumno][materias] = (int) (Math.random() * 10);
				 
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
		
		//Calculamos media de cada alumno 
	
		double media;
		for (int alumno = 0; alumno<NUM_ALUMNOS; alumno++ ) { //recorre la fila

			int suma = 0;
			for (int materias = 0; materias<NUM_MATERIAS; materias++) { //recorre la columna
				suma = suma + notas[alumno][materias];
				 
			}
			media = (double) suma /NUM_MATERIAS;
			System.out.println("La media del alumno " + alumno + " es: " + media);
		}
		
		System.out.println("\n");
		
		//Calculamos la media de cada materia
		
		double mediaMateria;
		for (int materias = 0; materias<NUM_MATERIAS; materias++) { //recorre la columna

			int suma = 0;
			for (int alumno = 0; alumno<NUM_ALUMNOS; alumno++) { //recorre la fila
				
				suma = suma + notas[alumno][materias];
				 
			}
			mediaMateria = (double) suma /NUM_MATERIAS;
			System.out.println("La media de la materia " + materias + " es: " + mediaMateria);
		}


	}

}
