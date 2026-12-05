/*
 * Objetivo: pedir números y sumarlos mientras sean != 0, pero mejor escrito, si inicializar el numero en 1.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 05/10/26
 */ 

package bucles;

import java.util.Scanner;

public class BucleWhile1_2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int numero;
		int suma = 0;
		
		System.out.println("Dime un número: (para  terminar 0)");
		numero = teclado.nextInt();
		
		while  (numero !=0) {
			suma = suma + numero;
			System.out.println("Dime un número: (para  terminar 0)");
			numero = teclado.nextInt();
			
		}
		System.out.println("La suma es: " + suma);
		

	}

}
