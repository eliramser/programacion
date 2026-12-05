package cadenas;

import java.util.Scanner;

public class Monedas {

	public static void main(String[] args) {	
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dame el numerador: ");
		int numerador = teclado.nextInt();
		
		System.out.println("Dame el denominador: ");
		int denominador = teclado.nextInt();
		teclado.nextLine();
		
		System.out.println("Dime la moneda: ");
		String moneda = teclado.nextLine();
		
		double resultado = (double)numerador/denominador;
		
		System.out.printf("El resultado de dividir %d entre %d es %.4f%s", numerador, denominador, resultado, moneda);

	}

}
