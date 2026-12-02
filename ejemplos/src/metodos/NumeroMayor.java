/*
 * Objetivo: Pedir tres numeros y decir cual es el mayor
 * 
 */

package metodos;

import java.util.Scanner;

public class NumeroMayor {

	public static void main(String[] args) {
		 
		Scanner teclado = new Scanner(System.in);
		
		int numero1;
		int numero2;
		int numero3;
		int numero4;
		
		System.out.println("Dame un numero: ");
		numero1 = teclado.nextInt();
		
		System.out.println("Dame un numero: ");
		numero2 = teclado.nextInt();
		
		System.out.println("Dame un numero: ");
		numero3 = teclado.nextInt();
		
		System.out.println("Dame un numero: ");
		numero4 = teclado.nextInt();
		
		int numeroMayor;
		
		
		if ((numero1>numero2) && (numero1>numero3) && (numero1>numero4)) {
			numeroMayor = numero1;
		} else if ((numero2>numero1) && (numero2 > numero3) && (numero2>numero3)) {
			numeroMayor = numero2;
		} else if ((numero3>numero1) && (numero3 > numero2) && (numero3 > numero4)) {
			numeroMayor = numero3;
		} else if ((numero4>numero1) && (numero4 > numero2) && (numero4 > numero3)) {
			numeroMayor = numero4;
		}
		
		//int numeroMenor =0 ;
		/*if ((numero1<numero2) && (numero1<numero3) && (numero1<numero4)) {
			numeroMenor = numero1;
		} else if ((numero2<numero1) && (numero2 < numero3) && (numero2<numero3)) {
			numeroMenor = numero2;
		} else if ((numero3<numero1) && (numero3 < numero2) && (numero3 < numero4)) {
			numeroMenor = numero3;
		} else if ((numero4<numero1) && (numero4 < numero2) && (numero4 < numero3)) {
			numeroMayor = numero4;
		}*/

		//.out.println("El numero mayor es: " + numeroMayor);
		

	}


}
