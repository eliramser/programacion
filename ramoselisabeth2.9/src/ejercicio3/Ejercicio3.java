/*
 * Objetivo: Mosstrar por pantalla los múmero pares entre 1 y 200, sumando de dos en dos.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 19/10/2026
 */

package ejercicio3;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		int numeroTotales = 200;
		
		
		for (int i = 1 ; i <= numeroTotales; i++) {
			
			if (i%2==0) {
				System.out.println(i);
			}
		}
	

	}

}
