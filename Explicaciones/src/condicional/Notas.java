/*
 * Objetivo: pedir una nota al usuario y, si es mayor o igual que 5, mostrara por pantalla uun mensaje que notificara que esta aprobado.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 01 de octubre de 2026
 */

package condicional;

import java.util.Scanner;

public class Notas {

	public static void main(String[] args) {
		
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dime tu nota: ");
		float nota = teclado.nextFloat();
		
		if ((nota <= 10) && (nota >= 1)) { //La nota es válida
			
			if (nota < 5 ) {
				System.err.println("INSUFICIENTE ");
				
			} else {
				
				if (nota < 6) {
					System.out.println("SUFICIENTE");
					
				} else {
					
					if ((nota>= 6) && (nota < 7)) {
						System.out.println("BIEN");
						
					}else {
						
						if ((nota >= 7) && (nota<9)) {
							System.out.println("NOTABLE");
							
						} else {
							
							if ((nota >= 9) && (nota<= 10)) {
								System.out.println("SOBRESALIENTE");
							}
						}
					}
				}
			}
			
		}else {			//la nota no es valida

			System.out.println("La nota no es valida");
		}
	}

}
