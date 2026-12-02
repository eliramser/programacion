/*
 * Objetivo: Advinar el numero que esta pensado el usuario 
 * Nombre:  Elisabeth Ramos Serón 
 * Fecha: 28/10/2026
 */


package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {
	
	public static void main(String[] args) {
		
		System.out.println("Piensa un numero del 1 al 100.");
		
		Scanner teclado = new Scanner(System.in);
		int numeroUsuario;
		System.out.println("Dime el numero: ");
		numeroUsuario = teclado.nextInt();
		teclado.nextLine();
		
		
		String ayudaUsuario = " ";
		int numeroMaquina = 0;
		int maximo =100, minimo =0;
		
		do {
			
			numeroMaquina = (minimo + maximo)/2;
			System.out.println(numeroMaquina);
			System.out.println("¿Es mayor, menor o igual? ");
			ayudaUsuario = teclado.nextLine();
			
			if (ayudaUsuario.equalsIgnoreCase("mayor")){
				minimo = numeroMaquina +1; //El numero es mayor, aumentamos el minimo
			} else if (ayudaUsuario.equalsIgnoreCase("menor")) {
				maximo = numeroMaquina - 1; //El numero es menor, disminiumos el maximo
			} else if (ayudaUsuario.equalsIgnoreCase("igual")) {
				System.out.println("El numero es: " + numeroMaquina);
			} else {
				System.out.println("Respuesta no valida. Tienes que decir: mayor, menor o igual.");
			}
			
			
			
		}while (ayudaUsuario.equals("menor") || ayudaUsuario.equals("mayor"));
		
		System.out.println("El numero es: " + numeroMaquina);
		
		teclado.close();
	}

}
