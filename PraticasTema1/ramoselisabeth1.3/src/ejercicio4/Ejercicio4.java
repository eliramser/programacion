/*
 * Objetivo: pedir al usurio un valor y almacene esa variable en tipo double. 
 * Después, se le aplicara las siguientes funciones de Math (ceil. floor, round)
 * 
 *  Nombre: Elisabeth Ramos Serón 
 *  Fecha: 01 de otubre de 2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		double num1;
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame un valor: ");
		num1 = teclado.nextDouble();
		
		double redondeoNumero;
		redondeoNumero = Math.round(num1); //Redondea al numero mas cercano
		System.out.println("Redondeo al más cercano: " + redondeoNumero);
		
		double numeroMayor;
		numeroMayor = Math.ceil(num1); //Redondea al numero mayor entero o igual
		System.out.println("Redondeo, buscando al mayor o igual entero: " + numeroMayor); 
		
		double numeroMenor;
		numeroMenor = Math.floor(num1); //Redondea al numero menor o igual.
		System.out.println("Redondeo, buscando al menor o igual enter: " + numeroMenor);
	}

}
