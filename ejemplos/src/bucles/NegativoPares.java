/*
 * Objetivo: Crear un programa donde se pida numeros al usuario, hasta que uno de ellos sea negativo. Cuando el bucle haya terminado, realizar la suma de todos los pares. 
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 05/10/26
 */

package bucles;

import java.util.Scanner;

public class NegativoPares {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int numero;
		int sumaPares = 0;
		
		System.out.println("Dame un numero: ");
		numero = teclado.nextInt();
		
		
		
		while (numero >=0) {
			
			System.out.println("Dame un numero: ");
			numero = teclado.nextInt();
			if (numero%2 == 0) {
				sumaPares = sumaPares + numero;
			}
			
		}
		
		System.out.println("La suma de los numeros introducidos es: " + sumaPares);
		

	}
}

