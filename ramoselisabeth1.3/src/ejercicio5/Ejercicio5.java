/*
 * Objetivo: Se solicitará dos numeros al usuario y se calulara: numero menor, primer valor elevado al segundo,
 * la raiz cuadrada del primer numero y por ultimo el valor random  del segundo. Imprimiendo los datos por pantalla.
 * 
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 01 de octubre de 2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		 float num1;
		 float num2;
		 
		 Scanner teclado = new Scanner(System.in);
		 
		 System.out.println("Dame un valor: ");
		 num1 = teclado.nextFloat();
		 
		 System.out.println("Dame un segundo valor: ");
		 num2 = teclado.nextFloat();

		 float numeroMenor;
		 numeroMenor = Math.min(num1, num2);
		 System.out.println("El valor más pequeño es: " + numeroMenor);
		 
		 double numeroElevado;
		 numeroElevado = Math.pow(num1, num2);
		 System.out.println("El valor de elevar el primero al segundo es: " + numeroElevado);
		 
		 double raizCuadrada;
		 raizCuadrada = Math.sqrt(num1);
		 System.out.println("La raiz cuadrada del primero es: " + raizCuadrada);
		 
		 double numeroAleatorio;
		 numeroAleatorio = Math.random() * num2;
		 System.out.println("El valor random del segundo es: " + numeroAleatorio);

	}

}
