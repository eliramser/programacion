package fechas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

public class OperacionesFechas {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		//LocalDate fecha1;
		
		//Opcion 1: Generar objetos a partir de datos int 
		/*System.out.println("Dame un año: ");
		int anyo = teclado.nextInt(); //dia mes y año Calcular los años, meses y dias desde esa fecha actual
		
		System.out.println("Dame un mes: ");
		int mes  = teclado.nextInt();
		
		System.out.println("Dame un dia: ");
		int dia = teclado.nextInt();
		
		fecha1 = LocalDate.of(anyo, mes, dia);
		
		System.out.println(fecha1.toString()); //Sin el to String da igual ya que da por hecho que llama a ese metodo
		*/
		//Opcion 2: Generar objetos a partir de String

		//LocalDate fechaNacimiento;
		System.out.println("Dime tu fecha de nacimiento (aaaa-mm-dd): ");
		String fechaNacimiento = teclado.nextLine();
		
		
		LocalDate diaNacimiento;
		diaNacimiento = LocalDate.parse(fechaNacimiento);
		System.out.println(diaNacimiento.getDayOfWeek());
		
		LocalTime hora1;
		System.out.println("Dame una hora: ");
		int hora = teclado.nextInt();
		System.out.println("Dame unos minutos: ");
		int minutos = teclado.nextInt();
		hora1 = LocalTime.of(hora, minutos);
		System.out.println(hora1);
		
		LocalTime hora2;
		String cadenaAhora = "15:30";
		hora2 = LocalTime.parse(cadenaAhora); //Convirtiendo la cadena de caracteres en una hora
		
		LocalDateTime ahora;
		ahora = LocalDateTime.of(diaNacimiento, hora1);
		System.out.println(ahora);
		
		LocalDateTime ahora1 = LocalDateTime.now();
		System.out.println(ahora1);
		/*
		fecha2 = LocalDate.parse(cadena);
		System.out.println(fecha2);
		
		LocalDate fecha3;
		fecha3 = fecha2.plusMonths(2);
		System.out.println(fecha3);
		
		LocalDate fechaHoy = LocalDate.now();
		System.out.println(fechaHoy.lengthOfMonth());
		*/
		
		//Pedir al usuario su fecha de nacimiento y decir en que dia de la semana es
		


	}

}
