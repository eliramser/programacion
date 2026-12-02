/*
 * Objetivo: Pedir al usuario una serie de datos, para comprobar los requisitos de ser mayor de edad y haber obtenido una nota mayor que 7
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 07/10/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner techado = new Scanner(System.in);
		
		String nombre;
		byte edad;
		float notaAcademica;
		
		System.out.println("Dime tu nombre: ");
		nombre = techado.nextLine();
		
		System.out.println("Dime tu edad: ");
		edad = techado.nextByte();
		
		System.out.println("Dime tu nota academica: ");
		notaAcademica = techado.nextFloat();
		
		if ((edad >= 18) && (notaAcademica > 7)) {
			System.out.println(nombre + ", usted ha sido admitido en el curso, cumple las condiciones requeridas.");
		} else {
			System.out.println(nombre + ", lo sentimos, no ha sido admitido en el curso ya que no cumple los requisitos mínimos");
		
		
		

		}
	}
}


