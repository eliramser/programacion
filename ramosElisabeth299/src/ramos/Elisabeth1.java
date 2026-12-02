/*
 * Objetivo: Se introduciran productos hasta que se introduzca la palabra "fin"
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 26/11/2026
 */

package ramos;

import java.util.Scanner;

public class Elisabeth1 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String nombreProducto;
		int cantidadProductos;
		String palabraFin = "fin";
		
		
		
		do {
			
			System.out.println("Dime el nombre del producto: ");
			nombreProducto = teclado.nextLine(); 
			
			System.out.println("Dime la cantidad de productos: ");
			cantidadProductos = teclado.nextInt();
			if (cantidadProductos < 0 || cantidadProductos > 15) {
				System.out.println("Error!Dime la cantidad de productos: ");
				cantidadProductos = teclado.nextInt();
			}
			
			//Importe total de los productos
			double precioTotal, precio10 ,precio11, precio12, resto;
			
			precio10 = 10 * 20.33;
			precio11 = 1 * 18.66;
			precio12 = 1 * 18.66;
			resto = 16 * (cantidadProductos -12);
		
			precioTotal = precio10 + precio12 + precio11 + resto;
			
			System.out.println(" El importe total de " + nombreProducto + "es de " + precioTotal + " correspondiente a " + cantidadProductos + " unidades");
			
		} while (nombreProducto.equalsIgnoreCase(palabraFin));	
		
		

	}
	

}
