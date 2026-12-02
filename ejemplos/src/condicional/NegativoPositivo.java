/*
 * Objetivo: Decir si un numero es positivo o negativo, y si es par o impar
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 02/10
 */

package condicional;

import java.util.Scanner;

public class NegativoPositivo {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
	
		System.out.println("Dime un numero: ");
		int num1 = teclado.nextInt();
		
		if (num1 >= 0) {
			
			if (num1%2 == 0) {
			System.out.println("El numero " + num1 + " es positivo y par");
			
			}else {
				System.out.println("El numero " + num1 + " es positivo e impar");
			}
		}else {
			
			if (num1%2 == 0) {
				System.out.println("El numero " + num1 + " es negativo e par");
			} else {
				System.out.println("El numero " + num1 + " es negativo y impar");
			}
		}
			
		

	

}
}
