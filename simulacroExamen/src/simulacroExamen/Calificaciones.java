/*
 * Objetivo: Calculo de notas 
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 23/11/2026
 */

package simulacroExamen;

public class Calificaciones {

	public static void main(String[] args) {
		
		// Tamaño de la matriz
		final int NUM_ALUMNOS = 8; 
		final int NUM_MATERIAS = 4;
		
		String[] nombreAlumno = { "José", "Miguel", "Juan", "Pedro", "María", "Irene", "Carmen", 
				"Gracia "};
		
		String[] nombreMaterias = {"Lengua", "Ingles", "Fisica", "Musica"};
		
		double notas[][] = new double[NUM_ALUMNOS][NUM_MATERIAS];
		
//------------------------Formación de la matriz-----------------------------------
	
		for (int alumno = 0; alumno < notas.length; alumno++) {
			
			for (int materia = 0; materia < notas[alumno].length; materia++) {
				notas[alumno][materia] = 1 + (int) (Math.random() * 10); 

			}
		}
		
		//Nombres de las materias
		System.out.printf("%-15s", "");

		for (int materia = 0; materia < nombreMaterias.length; materia++) {
			System.out.printf("%-20s", nombreMaterias[materia]);
				
		}
		System.out.println();

		//Notas de cada alumno
		for (int alumno = 0; alumno < NUM_ALUMNOS; alumno++) {

			System.out.printf("%-15s", nombreAlumno[alumno]);

			for (int materia = 0; materia < NUM_MATERIAS; materia++) {
				System.out.printf("%-20.1f", notas[alumno][materia]);
			}

			System.out.println();
		}
		
		//Media de los alumnos
		double [] mediaAlumnos;
		mediaAlumnos = calcularMediaAlumno(notas);
		
	
		System.out.println("\nMedias de los alumnos:");
		for (int i=0; i<mediaAlumnos.length; i++) {
			System.out.printf("%-15s : %.2f%n", nombreAlumno[i], mediaAlumnos[i]);
		}
		
		//Media de las materias
		double[] mediaMaterias = calcularMediaMateria(notas);

		System.out.println("\nMedias de las materias:");
		for (int i = 0; i < mediaMaterias.length; i++) {
		    System.out.printf("%-15s : %.2f%n", nombreMaterias[i], mediaMaterias[i]);
		}
		
		//Mostrar notas mas bajas
		String notaBaja = notaMasBajaAlumno(nombreAlumno, mediaAlumnos);
		System.out.println("\nEl alumno con la media mas baja es: " + notaBaja);
		
		String asignaturaBaja = asinaturaInferior(nombreMaterias, mediaMaterias);
		System.out.println("\nLa asignatura inferior a 4 es: " + asignaturaBaja );
		
	}

	
	//Calcular media alumno
	public static double[] calcularMediaAlumno(double notas[][]) {
		
		double mediaAlumnos[];
		mediaAlumnos = new double[notas.length];
		
		for (int alumno = 0; alumno < notas.length; alumno++) { //alumnos
			double suma = 0;
			for (int materia = 0; materia < notas[alumno].length; materia++) {//materias
				suma = suma + notas[alumno][materia];
			}
			mediaAlumnos[alumno] = suma/notas[alumno].length;
			
		}
		
		return mediaAlumnos;

	}
	
		
	//calcular media de cada materia
	public static double[] calcularMediaMateria(double[][] notas) {
		
		double mediaMaterias[];
		mediaMaterias = new double[notas[0].length];
		
		for (int materia = 0; materia < notas[0].length; materia++) { //materias
			double suma = 0;
			for (int alumno = 0; alumno < notas.length; alumno++) {//alumno
				suma = suma + notas[alumno][materia];
			}
			mediaMaterias[materia] = suma/notas.length;
			
		}
		
		return mediaMaterias;
			
	}
	
	//Calcular nota mas baja alumno 
	public static String notaMasBajaAlumno(String[] nombres, double[] medias) {
		
		int minimo = 0;
		for (int i = 0; i<medias.length; i++) {
			if(medias[i] < medias[minimo]) {
				minimo = i;
			}
		}
		
		return nombres[minimo];
	}
	
	//Calcular asiganatura inferior a 4
	public static String asinaturaInferior(String[] asignaturas, double[] medias) {
		

		int i = 0;
		boolean encontrado = false;
		String asignatura = " ";
		
		do {
			if(medias[i] < 4) {
				asignatura = asignaturas[i];
				encontrado = true;
			}
			i++;
			
		}while (encontrado == false &&  i < medias.length);
		
		return asignatura;
		
	}
}

