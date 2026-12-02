/*
 * Objetivo: Imprimir triangulo de caracteres
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 19/11/2026
 */

package ejercicio14;

import java.util.Scanner;

public class Ejercicio14 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String caracter;
		int cantidadAltura;
		
		System.out.println("Dame un caracter: "); 
		caracter = teclado.nextLine();
		
		System.out.println("Dame un numero para la altura: ");
		cantidadAltura = teclado.nextInt();
		
		piramideDeCaracteres(caracter, cantidadAltura);
		

	}
	
	public static void piramideDeCaracteres(String letra, int altura) {
		
		for (int i = 1; i <= altura; i++) {
            
            for (int j = i; j < altura; j++) { //Imprime espacios
                System.out.print(" ");
            }
            
            for (int k = 1; k <= (2 * i - 1); k++) { //Imprime los caracteres
                System.out.print(letra);
            }
            
            System.out.println();
        }
	}

}
