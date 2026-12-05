/*
 * Objetivo: pedir números y sumarlos mientras sean != 0
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 05/10/26
 */

package bucles;

import java.util.Scanner;

public class BucleWhile {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int numero = 1; //Inicializamos el numero a 1 para darle un valor y entre en el bucle
		int suma = 0;
		
	
		while  (numero !=0) {
			System.out.println("Dime un número: (para  terminar 0)");
			numero = teclado.nextInt();
			suma = suma + numero;
			
			
		}
		System.out.println("La suma es: " + suma);
		
		

	}

}
