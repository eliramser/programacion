/*
 * Objetivo: pedir dos numeros al usuario y intercambiar esos dos valores, imprimiendolos por pantalla. 
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 01 de octubre de 2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		float num1;
		float num2;
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Dame un numero: ");
		num1 = teclado.nextFloat();
		
		System.out.println("Dame otro numero: ");
		num2 = teclado.nextFloat();
		
		num1 = num1 + num2; //num1 = 5 y num2 = 3 -> total = 8
		num2 = num1 - num2; // 8-3 = 5 (num1 = 8 ; num2 =5)
		num1 = num1 - num2; //8-5 =3
		
		System.out.println("La variables intercambiadas son: " + num1 + " y " + num2);
		
		

	}

}
