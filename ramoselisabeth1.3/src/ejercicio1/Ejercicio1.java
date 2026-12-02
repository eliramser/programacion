/*
 * Objetivo: Pedir los datos al usuario y calcular con ellos el salario bruto 
 * y mostrar su ficha por pantalla.
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 30 de ostubre de 2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		String nombre;
		String apellido;
		String fecha;
		float salarioBruto;
		byte añosTrabajando;
		
		Scanner teclado = new Scanner(System.in);
		
	
		System.out.println("Dime tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.println("Dime tu apellido: ");
		apellido = teclado.nextLine();
		
		System.out.println("Dime tu fecha de nacimiento: ");
		fecha = teclado.nextLine();
		
		System.out.println("Dime tu salario bruto: ");
		salarioBruto = teclado.nextFloat();
		
		System.out.println("Dime los años que llevas trabajando en la empresa: ");
		añosTrabajando = teclado.nextByte();
		
		float salarioNeto;
		salarioNeto = 0.15f;
		salarioNeto = salarioBruto - (salarioBruto* salarioNeto);
		
		float aumentoMensual;
		float salarioBrutoTotal;
		aumentoMensual = 0.02f;
		aumentoMensual = salarioBruto * aumentoMensual;
		salarioBrutoTotal = aumentoMensual * añosTrabajando;
		
		
		
		System.out.println("Estimad@ " + nombre + " " + apellido + ", su salario bruto es "
				+ salarioBruto + ", teniendo en cuenta un IRPF del 15%, su salario neto es " 
				+ salarioNeto + "\nDebido a sus " + añosTrabajando + " años trabajando en la empresa, su salario se icrementará en un 2% por cada año. El aumento es de " + aumentoMensual + 
				" y el salario bruto total es " + salarioBrutoTotal);
		
		
		

}
}
