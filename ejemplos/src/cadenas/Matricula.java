/*
 * Objetivo: pedir una matricula hasta que me de una valida
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 06/11/2026
 */

package cadenas;

import java.util.Scanner;

public class Matricula {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		//cuatro numeros y 3 letras = matricula 
		
		String matricula, patron; 
		
		patron = "[0-9]{4}[A-Z]{3}";
		
		do {
			
			System.out.println("Dime una matricula: ");
			matricula = teclado.nextLine();
			matricula = matricula.toUpperCase();
			
		} while (!matricula.matches(patron));
		
		
		System.out.println("La matricula valida es: " + matricula);
		 
		
		

	}

}
