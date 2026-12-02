/*
 * Objetivo: Pedirle tres datos al usuario
 * Autor: Elisabeth Ramos Serón 
 * Fecha: 24 de septiembre de 2026
 */

package datosScanner;

import java.util.Scanner;

public class PedirDatos {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String nombre;
		System.out.println("Dame tu nombre:");
		nombre = teclado.nextLine();
		
		byte edad;
		System.out.println("Dame tu edad:");
		edad = teclado.nextByte();
		
		float altura;
		System.out.println("Dame tu altura:");
		altura = teclado.nextFloat();
	}

}
