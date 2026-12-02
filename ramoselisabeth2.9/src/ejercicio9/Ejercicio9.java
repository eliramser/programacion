/*
 * Objetivo: Suma y producto de los 1 primeros numeros naturales
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 22/10/2026
 */

package ejercicio9;

public class Ejercicio9 {

	public static void main(String[] args) {
		
		int numerosNaturales = 10;
		int sumaNumeros = 0;
		int productoNumeros =1;
		
		for (int i=1; i<=numerosNaturales; i++ ) {
			sumaNumeros = sumaNumeros + i;
			productoNumeros = productoNumeros * i;
		}
		
		System.out.println("La suma de los " + numerosNaturales + " primeros numeros naturales es: " + sumaNumeros + 
				", y el producto es: " + productoNumeros);

	}

}
