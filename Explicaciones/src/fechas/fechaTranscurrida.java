/*
 * Objetivo: pedir una fecha y calcular el tiempo transcurrido hasta hoy
 * Nombre: Elisabeth Ramos Serón
 * Fecha: 30/11/2026
 */

package fechas;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class fechaTranscurrida {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		LocalDate fechaHoy = LocalDate.now();
		LocalTime horaActual = LocalTime.now();
		
		System.out.println("Dime una fecha (aaaa-mm-dd): ");
		String fechaDada = teclado.nextLine();
		
		LocalDate fecha;
		fecha = LocalDate.parse(fechaDada);
		System.out.println(fecha);
		
		
		
		//Diferencia entre la fecha actual y la fecha 
		long años = ChronoUnit.YEARS.between(fecha, fechaHoy);
		long dias = ChronoUnit.DAYS.between(fecha, fechaHoy);
		long meses = ChronoUnit.MONTHS.between(fecha, fechaHoy);
		
		System.out.println("\n" );
		
		System.out.println("Faltan " +años + " años, " + meses + " meses y " + dias + " días hasta la fecha de hoy " + fechaHoy);
		
		
		LocalTime hora;
		System.out.println("Dime una hora: (hh:mm) ");
		String horaDada = teclado.nextLine();
		
		hora = LocalTime.parse(horaDada);
		
		LocalDateTime fechaCompleta;
		fechaCompleta = LocalDateTime.of(fecha, hora);
		
		System.out.println(fechaCompleta);
		
		Duration duracion;
		duracion = Duration.between(horaActual, hora);
		
		long horas = ChronoUnit.HOURS.between(hora, horaActual);
		long minutos = ChronoUnit.MINUTES.between(hora, horaActual);
		long segundos = ChronoUnit.SECONDS.between(hora, horaActual);
		
		System.out.println("\nFaltan " +horas + " horas, " + minutos + " minutos y " + segundos + " segundos hasta la hora de hoy " + horaActual);

	}

}
