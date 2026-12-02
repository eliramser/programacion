/*
 * Objetivo: pedir un numero como dia de la semana y escribir en letra que dia de la semana es.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 01/10/26
 */


package condicional;

import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		
		int numero;
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame un numero: ");
		numero = teclado.nextInt();
		
		switch (numero) {
		case 1:
			System.out.println("Lunes");
			break;
		case 2:
			System.out.println("Martes");
			break;
		case 3:
			System.out.println("Miercoles");
			break;
		case 4:
			System.out.println("Jueves");
			break;
		case 5:
			System.out.println("Viernes");
			break;
		case 6:
			System.out.println("Sabado");
			break;
		case 7:
			System.out.println("Domingo");
			break;
		default:
			System.out.println("Ese numero no es válido");
			 
		}

	}

}
