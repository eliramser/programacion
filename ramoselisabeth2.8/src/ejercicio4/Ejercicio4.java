/*
 * Objetivo: Solicitar valores positivos y parar cuando se introduzca un 0. Mostrar los numero mayores que 0 y la media de los mismos.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 14/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		int numero, contador =0;
		double media, suma = 0.0;
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Introduce un valor positivo: ");
		numero = teclado.nextInt();
		while (numero > 0) {
			suma = suma + numero;
			System.out.println("Introduce un valor: (parara cuando se introduzca el 0");
			numero = teclado.nextInt();
			contador = contador + 1;
		}
		
		media = suma /contador;
		
		System.out.println("Se han introducido: " + contador + ", cuya media es: " + media);

	}

}
