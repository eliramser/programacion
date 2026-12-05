/*
 * Objetivo: Mostrar para cada alumno la materia del primer suspenso.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 26/10/2026
 */

package matrices;

public class MateriasSuspensas {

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
		
		for (int alumno = 0; alumno<notas.length; alumno++ ) { //recorrre la fila de alumnos
			int materia = 0;
			boolean encontrado = false;
			do {
				if (notas[alumno][materia] > 5) {
					encontrado = true;
				}
				materia++;
				
			}while(materia <notas[alumno].length && encontrado == false); //recorre la columna hasta encontrar el primer suspenso
			
			System.out.print("Alumno " + alumno + ":");
			if (encontrado == true) {
				System.out.println("La primera materia suspensa es: " + --materia);
			} else {
				System.out.println("No hay materias supensas");
			}
		
		}
		
		
		

	}

}
