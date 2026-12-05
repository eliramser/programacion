/*
 * Objetivo: ampliar el programa anterior, donde se le asigna un salario segun los años de experiencia
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 08/10/2026
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		String nombre;
		String apellidos;
		byte edad;
		float salarioDeseado;
		byte anyoExperiencia;
		byte proyectosTrabajados;
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Dame tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.println("Dame tus apellidos: ");
		apellidos = teclado.nextLine();
		
		System.out.println("Dame tu edad: ");
		edad = teclado.nextByte();
		
		System.out.println("Dame el salario: ");
		salarioDeseado = teclado.nextFloat();
		
		if (salarioDeseado < 30000 || edad < 45 ) {
			System.out.println("Dime tus años de experiencia: ");
			anyoExperiencia = teclado.nextByte();
			
			System.out.println("Dime en cuantos proyectos has trabajado: ");
			proyectosTrabajados = teclado.nextByte();
			
			if (proyectosTrabajados > 3 && anyoExperiencia > 2) {
				if (proyectosTrabajados > 5 || anyoExperiencia > 5){
					System.out.println("Enhorabuena. Ha sido contratado y su salario anual sera: 30000€.");
				} else {
					System.out.println("Enhorabuena. Ha sido contratado y su salario anual sera: 25000€.");
				}
				
			} else {
				System.out.println("Lo sentimos pero no cumple nuestro perfil.");
			}
			
					
		} else {
			System.out.println("Lo sentimos pero no cumple nuestro perfil");

		}
		


	}

}
