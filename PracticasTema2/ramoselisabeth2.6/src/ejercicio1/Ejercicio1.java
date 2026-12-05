/*
 * Objetivo: Solicitar dos numeros al usuario y comprobar si num1 es mayor que num2 o igual, y mostrar por pantalla el resultado.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 05/10/26
 */


package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		 int num1;
		 int num2;
		 
		 Scanner teclado = new Scanner(System.in);
		 
		 System.out.println("Dame un numero: ");
		 num1 = teclado.nextInt();
		 
		 System.out.println("Dame otro numero: ");
		 num2 = teclado.nextInt();
		 
		 if (num1 > num2) {
			 System.out.println("El numero " + num1 + " es mayor que " + num2);
		 }else if (num1<num2) {
			 System.out.println("El numero " + num2 + " es mayor que " + num1);
			 
		 }else if (num1==num2){
			 System.out.println("Los dos numeros son iguales");		
			 }

	}

}
