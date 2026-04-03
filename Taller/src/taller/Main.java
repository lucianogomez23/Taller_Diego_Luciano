// Luciano Román Gómez Arcos / 21.786.621-9 / ICCI
// Diego Fernando Meneses Cordovez / 22.087.010-3 / ICCI

package taller;

import java.util.Scanner;

public class Main {
	
	static Scanner scanner = new Scanner(System.in);
	static Scanner archivo;

	public static void menuPrincipal() {	

			System.out.println("1) Menu de Usuarios");
			System.out.println("2) Menu de Analisis");
			System.out.println("3) Salir");	
	}
	
	public static void menu2() {
		System.out.println("1) Registrar actividad.");
		System.out.println("2) Modificar actividad.");
		System.out.println("3) Eliminar actividad.");	
		System.out.println("4) Cambiar contraseña.");		
		System.out.println("5) Salir.");
		
	}
	
	public static void menuAnalisis() {	
		System.out.println("Bienvenido al menu de analisis!");
		System.out.println();
		System.out.println("Que deseas realizar?");
		System.out.println();
		System.out.println("1) Actividad más realizada");
		System.out.println("2) Actividad más realizada por cada usuario");	
		System.out.println("3) Usuario con mayor procastinacion");		
		System.out.println("4) Ver todas las actividades");
		System.out.println("5) Salir");
		System.out.println();
	}
	
	public static int valorMenu() {		
		try 
		{
			int q = 0;
			menuPrincipal();
			System.out.print("> ");
			q = Integer.parseInt(scanner.nextLine());
			
			if (q < 1 || q > 3) {
				System.out.println("Por favor ingresar uno de los valores del menú. (1, 2, 3).");
				return valorMenu();		
			}
			
			return q;
			
		}catch(IllegalArgumentException e){			
			System.out.println("Por favor, solo se permiten valores numericos (1, 2 y 3).");
			return valorMenu();
		}
	}
	
	public static int valorActividad() {		
		try 
		{
			int q = 0;
			System.out.print("> ");
			q = Integer.parseInt(scanner.nextLine());
			
			if (q < 1 || q > 5) {
				System.out.println("Por favor ingresar uno de los valores del menú. (1, 2, 3, 4 y 5).");
				return valorActividad();		
			}
			
			return q;
			
		}catch(IllegalArgumentException e){			
			System.out.println("Por favor, solo se permiten valores numericos (1, 2, 3, 4 y 5).");
			return valorActividad();
		}
	}
	
	public static int valorAnalisis() {		
		try 
		{
			int q = 0;
			System.out.print("> ");
			q = Integer.parseInt(scanner.nextLine());
			
			if (q < 1 || q > 5) {
				System.out.println("Por favor ingresar uno de los valores del menú. (1, 2, 3, 4 y 5).");
				return valorAnalisis();		
			}
			
			return q;
			
		}catch(IllegalArgumentException e){			
			System.out.println("Por favor, solo se permiten valores numericos (1, 2, 3, 4 y 5).");
			return valorAnalisis();
		}
	}
}
