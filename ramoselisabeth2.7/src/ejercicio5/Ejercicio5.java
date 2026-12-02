/*
 * Objetivo: Hacer la operacion que indique el usuario con dos numeros
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 14/10/2026
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		float num1, num2;
		int operacion;
		float resultado;
		
		System.out.println("Introduzca el valor 1: ");
		num1 = teclado.nextFloat();
		
		System.out.println("Introduzca el valor 2: ");
		num2 = teclado.nextFloat();
		
		
		System.out.println("Indique la operacion que quiere realizar, insertando el numero correspondinente. \n" + 
		"(1) Suma \n(2) Resta \n(3) Multiplicación \n(4) División\n");
		operacion =teclado.nextInt();
		
		
		if (operacion == 1) {
			resultado = num1 + num2;
			System.out.println("El resultado es: " + resultado);
		} else if (operacion == 2){
			resultado = num1 - num2;
			System.out.println("El resultado es: " + resultado);
		}else if (operacion == 3) {
			resultado = num1 * num2;
			System.out.println("El resultado es: " + resultado);
		}else if (operacion == 4) {
			resultado = num1/num2;
			System.out.println("El resultado es: " + resultado);
		}
		
		
		
		
		
		
		
	}
}
