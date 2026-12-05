package metodos;

import java.util.Scanner;

public class MayorConMetodo {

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
		
		int mayor12, mayor34, mayor;
		
		mayor12 = mayor(numero1,numero2);
		mayor34 = mayor(numero3,numero4);
		mayor = mayor(mayor12,mayor34);
		System.out.println(mayor);
		
		mayor = mayor(mayor(numero1,numero2), mayor(numero3,numero4));
		System.out.println(mayor);

	}
	
	//Calcula el mayor de dos numeros
	public static int mayor(int num1, int num2) {
		
		int mayor; 
		
		if (num1>num2) {
			mayor = num1;
		} else {
			mayor = num2;
		}
		
		return mayor;
	}

}
