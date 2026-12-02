/*
 * Objetivo: Comprobar fecha
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 19/11/2026
 */

package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		int dia, anyo, mes;
		
		System.out.println("Introduce el dia, el mes y el año en ese orden: ");
		dia = teclado.nextInt();
		mes = teclado.nextInt();
		anyo = teclado.nextInt();
		
		if (comprobarFecha(dia, mes, anyo) == true) {
			System.out.println("La fecha es correcta");
		} else {
			System.out.println("La fecha es incorrecta");
		}
	}
	
	public static boolean comprobarFecha(int dia, int mes, int anyo) {
		
		boolean fecha = false;
		
		switch (mes) {
		case 1,3,5,7,8,10,12: //Comprobar meses con 31 dias 
			if (dia > 0 && dia<=31) {
				fecha = true;
			}
		break;
		case 4,6,9,11: //Comprobar meses con 30 dias 
			if (dia<=30) {
				fecha = true;
			}
		break;
		case 2: //Comprobar mes de febrero
			if ((anyo%4) == 0) { 
				if (dia > 0 && dia <=29) {
					fecha = true;
				} 
			} else if (dia > 0 && dia <=28) {
				fecha = true;
			}
		break;
		}
		
		
		return fecha;
	}

}
