/*
 * Objetivo: Area y perimetro de un rectangulo
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 18/11/2026
 */

package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in) ;
		
		double altura;
		double ancho;
		
		System.out.println("Dame un ancho: ");
		ancho = teclado.nextDouble();
		
		System.out.println("Dame la altura: ");
		altura = teclado.nextDouble();
		
		System.out.println("El perimetro del rectangulo sería: " + perimetroRectangulo(ancho, altura));
		System.out.println("El area del rectangulo sería: " + areaRectangulo(ancho, altura));
		

	}
	
	public static double perimetroRectangulo(double ancho, double alto) {
		
		double perimetro = (ancho*2) + (alto*2);
		
		return perimetro;
	}
	
	public static double areaRectangulo(double ancho, double alto) {
		
		double area = (ancho * alto);
		
		return area;
	}

}
