/*
 * Objetivo: Comprobar mes
 * Nombre: Elisabeth Ramos Serón 
 * fecha: 25/11/2026
 */

package ejercicio3;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		int numero = 4;
		
		System.out.println(indicaMesDias(numero));
	}
	
	public static String indicaMesDias(int valor) {
		
		String fechaIndicada = " ";
		
		switch(valor) {
		case 1:
			fechaIndicada = "Enero, 31 dias";
			break;
		case 2:
			fechaIndicada = "Febrero, 28/29 días";
			break;
		case 3:
			fechaIndicada = "Marzo, 31 días ";
			break;
		default: 
			fechaIndicada = "El mes es incorrecto";
		
		}
		
		return fechaIndicada;
		
	}

}
