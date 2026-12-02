/*
 * Objetivo: auditoria de una empresa
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 25/11/2026
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		double salarioJefe, salarioEncargado, salarioOficinistas, presupuestoEmpresa;
		boolean proyectosTerminados;
		
		System.out.println("Rellena los siguientes datos: ");
		
		System.out.print("Salario del jefe: ");
		salarioJefe = teclado.nextDouble();
		
		System.out.print("Salario del encargado: ");
		salarioEncargado = teclado.nextDouble();
		
		System.out.print("Salario del oficista: ");
		salarioOficinistas = teclado.nextDouble();
		
		System.out.print("Presupuesto de la empresa: ");
		presupuestoEmpresa = teclado.nextDouble();
		
		System.out.println("¿Están acabados los proyectos? (true o false): ");
		proyectosTerminados = teclado.nextBoolean();
		
		System.out.println(auditoriaEmpresa(salarioJefe, salarioEncargado, salarioOficinistas, presupuestoEmpresa, proyectosTerminados));
		


	}
	
	public static boolean auditoriaEmpresa(double salarioJefe, double salarioEncargado, double salarioOficinistas, double presupuestoEmpresa, boolean proyectosTerminados) {
		
		boolean comprobacion = false;
		
		double gastosAcumulados = salarioJefe + salarioEncargado + salarioOficinistas;
		
		if (proyectosTerminados = true) {
			
			if (gastosAcumulados <= 20000) {
				if (presupuestoEmpresa <100000) {
					comprobacion = true;
					System.out.println("Enhorabuena!! Ha pasado la auditoría. Nos vemos el año que viene");
				}else {
					System.out.println("No ha pasado al auditoria ya que el presupuesto asignado de " + presupuestoEmpresa + " excede el limite establecido de 100000 euros");
				}
			} else {
				System.out.println("No ha pasado la auditoria ya que el gasto del personal es de " + gastosAcumulados + " y excede el limite mensual de 20000€");
			}
			
		} else {
			System.out.println("No ha pasado la auditoría ya que no ha terminado los proyectos acordados.");
		}
		
		return comprobacion;
		
	}

}
