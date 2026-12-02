/*
 * Objetivo: Calcular el descuento de un producto
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 25/11/2026
 */

package ejercicio2;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		double precio = 45.12;
		int cantidad = 15;
		int descuento = 20;
		
		precio = productosDescuento(precio, cantidad, descuento);
		
		System.out.println("Usted ha adquirido " + cantidad + " de productos de lapices, a un precio de " + precio + " euros la unidad. \n\nEl precio a pagar es " + (precio*cantidad) + ", pero al aplicarle el descuento de " 
				+ descuento + "% el precio final a pagar es: " + precio);
		

	}
	
	public static double productosDescuento(double precio, int cantidad, int descuento) {
		
		double precioConDescuento, precioTotal;
		
		//Calcualr precio a pagar = (precio *productos) - descuento entre 100
		
		precioTotal = precio * cantidad;
		precioConDescuento = (precioTotal * descuento) / 100;

		
		return precioConDescuento;
	}

}
