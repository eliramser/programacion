/*
 * Objetivo: Pediremos un número al usuario y se calculara el doble del mismo
 * Autor: Elisabeth Ramos Serón 
 * Fecha: 24 de septiembre de 2026
 */


package operaciones;

import java.util.Scanner;

public class CalcularDoble {

	public static void main(String[] args) {
		float unNumero;
		float segundoNumero;
		float suma;
		float resta;
		float multiplicacion;
		float division;
		boolean resultado, igual;

		Scanner teclado = new Scanner(System.in);
		
		
		System.out.println("Dame un número:");
		unNumero = teclado.nextFloat();
		
		float doble = unNumero*2;
		System.out.println("El doble del numero es:" + doble);
		
		System.out.println("Dame un segundo numero:");
		segundoNumero = teclado.nextFloat();
		
		suma = unNumero + segundoNumero;
		System.out.println("La suma de ambos numeros es:" + suma);
		
		resta = unNumero - segundoNumero;
		System.out.println("La resta de ambos numeros es:" + resta);
		
		multiplicacion = unNumero * segundoNumero;
		System.out.println("La multiplicacion de ambos numeros es:" + multiplicacion);
	
		division = unNumero / segundoNumero;
		System.out.println("La division de ambos numero es:" + division);
		
		resultado = unNumero >= segundoNumero;
		System.out.println("¿Es el numero " + unNumero + " mas grande que " + segundoNumero + "?: " + resultado);
		
		igual = unNumero == segundoNumero;
		System.out.println("¿El primer numero es igual al segundo?: " + igual);
		
	}

}
