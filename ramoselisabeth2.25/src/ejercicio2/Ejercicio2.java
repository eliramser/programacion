/*
 * Objetivo: Mostrar por pantalla el saludo segun la hora introducida.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 26/10/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		//Se utilizarán los tramos de 6 a 12, de 13 a 20 y de 21 a 5. respectivamente. Sólo se tienen
		//en cuenta las horas, los minutos no se deepen introducir por teclado.
		
		Scanner teclado = new Scanner(System.in);
		
		int hora;
		
		System.out.println("Dame una hora (sin minutos)");
		hora = teclado.nextInt();
		
		if (hora >=6 && hora <= 12) {
			System.out.println("Buenos días");
		} else if (hora >=13 && hora <=20) {
			System.out.println("Buenas tardes");
		} else if ((hora >= 21 && hora <= 23) || (hora >= 0 && hora <= 5)) {
			System.out.println("Buenas noches");
		}

	}

}
