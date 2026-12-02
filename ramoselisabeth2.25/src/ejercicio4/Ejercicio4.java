/*
 * Objetivo: Calcular el salario semanal de un trabajador.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 26/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int horasTrabajo;
		int pagoHoras;
		int masHoras;
		System.out.println("Dime cuantas horas has trabajado esta semana:  ");
		horasTrabajo = teclado.nextInt();
		
		if (horasTrabajo >= 41) {
			masHoras = horasTrabajo -40;
			pagoHoras = (40 * 12) + (masHoras * 16);
			System.out.println("El pago de sus " + horasTrabajo + " horas es: " + pagoHoras);
			
		} else if (horasTrabajo <= 40) {
			pagoHoras = horasTrabajo * 12;
			System.out.println("El pago de sus " + horasTrabajo + " horas es: " + pagoHoras);
		} 
	}

}
