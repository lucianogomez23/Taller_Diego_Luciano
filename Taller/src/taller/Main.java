// Luciano Román Gómez Arcos / 21.786.621-9 / ICCI
// Diego Fernando Meneses Cordovez / 22.087.010-3 / ICCI

package taller;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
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
	
	public static void main(String[] args) throws IOException {
		
		int q = 0;
		int actividad = 0;
		int analisis = 0;
		
		File file = new File("Usuarios.txt");
		archivo = new Scanner(file);
			
		String[] usuarios = new String[3];		 // LISTA DE LOS USUARIOS
		String[] contraseñas = new String[3];	// LISTA DE LAS CONTRASEÑAS
		
		int i = 0;
		
		while (archivo.hasNextLine()) {

		    String linea = archivo.nextLine();	    
		    
		    String[] partes = linea.split(";");

		    String nombre = partes[0];
		    String password = partes[1];
		    
		    usuarios[i] = nombre;
		    contraseñas[i] = password;
		    i++;
		}
		
		File file2 = new File("Registros.txt");
		Scanner archivoReg = new Scanner(file2);

		String[] usuarioReg = new String[300];
		String[] fechaReg = new String[300];
		int[] horasReg = new int[300];
		String[] actividadReg = new String[300];

		int cantRegistros = 0;

		while (archivoReg.hasNextLine()) {
		    String linea = archivoReg.nextLine();
		    String[] partes = linea.split(";");

		    usuarioReg[cantRegistros] = partes[0];
		    fechaReg[cantRegistros] = partes[1];
		    horasReg[cantRegistros] = Integer.parseInt(partes[2]);
		    actividadReg[cantRegistros] = partes[3];

		    cantRegistros = cantRegistros + 1;
		}
		while (q != 3) {
		    q = valorMenu();
			
			switch (q) {
			
			case 1:
				actividad = 0;
				System.out.print("Usuario: ");
				String usuario = scanner.nextLine();
				for (int x = 0 ; x < 3 ; x++) {
					
					if (usuario.equalsIgnoreCase(usuarios[x])) {
						
						System.out.print("contraseña: ");
						String contraseña = scanner.nextLine();
							
						if (contraseña.equals(contraseñas[x])) {
				            System.out.println("Acceso completo!");
				            System.out.println();
						}
						
						while (actividad != 5) {
				            System.out.println("Bienvenido " + usuarios[x] + "!");
				            System.out.println();
				            System.out.println("Que deseas realizar?");
				            System.out.println();
			                menu2();
			                actividad = valorActividad();
			                
			                switch (actividad) {
			                
			                case 1:
			                	if (cantRegistros < 300) {
			                        System.out.print("Ingrese la fecha: ");
			                        String nuevaFecha = scanner.nextLine();

			                        System.out.print("Ingrese las horas: ");
			                        int nuevasHoras = Integer.parseInt(scanner.nextLine());

			                        System.out.print("Ingrese la actividad: ");
			                        String nuevaActividad = scanner.nextLine();

			                        usuarioReg[cantRegistros] = usuarios[x];
			                        fechaReg[cantRegistros] = nuevaFecha;
			                        horasReg[cantRegistros] = nuevasHoras;
			                        actividadReg[cantRegistros] = nuevaActividad;

			                        cantRegistros = cantRegistros + 1;

			                        System.out.println("Actividad registrada correctamente.");
			                    } else {
			                        System.out.println("No hay espacio para registrar mas actividades.");
			                    }
			                	
			                	PrintWriter pw = new PrintWriter("Registros.txt");

			                	for (int j = 0; j < cantRegistros; j++) {

			                	    pw.println(usuarioReg[j] + ";" +fechaReg[j] + ";" +horasReg[j] + ";" +actividadReg[j]);
			                	}
			                	pw.close();
			                    break;
			                    
			                case 2:
			                	
			                    int[] pos = new int[300];
			                    int cont = 1;
			                    int opcion = -1;

			                    System.out.println("Cual actividad deseas modificar?");
			                    System.out.println();
			                    System.out.println("0) Regresar.");

			                    for (int y = 0; y < cantRegistros; y++) {
			                        if (usuarioReg[y].equalsIgnoreCase(usuarios[x])) {
			                            System.out.println(cont + ") " + usuarioReg[y] + ";" + fechaReg[y] + ";" + horasReg[y] + ";" + actividadReg[y]);
			                            pos[cont] = y;
			                            cont++;
			                        }
			                    }

			                    System.out.println();
			                    System.out.print("> ");
			                    opcion = Integer.parseInt(scanner.nextLine());

			                    if (opcion == 0) {
			                        System.out.println();
			                    }
			                    else if (opcion > 0 && opcion < cont) {

			                        int real = pos[opcion];
			                        int opcion2 = -1;

			                        System.out.println();
			                        System.out.println("Que deseas modificar?");
			                        System.out.println();
			                        System.out.println("0) Regresar.");
			                        System.out.println("1) Fecha");
			                        System.out.println("2) Duración");
			                        System.out.println("3) Tipo de actividad");
			                        System.out.println();
			                        System.out.print("> ");
			                        opcion2 = Integer.parseInt(scanner.nextLine());

			                        switch (opcion2) {


			                case 1:
	                            System.out.print("Ingrese nueva fecha: ");
	                            fechaReg[real] = scanner.nextLine();
	                            System.out.println();
	                            System.out.println("Actividad modificada con exito!");
	                            System.out.println();
	                            break;

	                        case 2:
	                            System.out.print("Ingrese nueva duracion: ");
	                            horasReg[real] = Integer.parseInt(scanner.nextLine());
	                            System.out.println();
	                            System.out.println("Actividad modificada con exito!");
	                            System.out.println();
	                            break;

	                        case 3:
	                            System.out.print("Ingrese nuevo tipo de actividad: ");
	                            actividadReg[real] = scanner.nextLine();
	                            System.out.println();
	                            System.out.println("Actividad modificada con exito!");
	                            System.out.println();
	                            break;

	                        default:
	                            System.out.println("Opcion invalida.");
	                        }

	                    } else {
	                        System.out.println("Opcion invalida.");
	                    }
			                    
	                	pw = new PrintWriter("Registros.txt");

	                	for (int j = 0; j < cantRegistros; j++) {

	                	    pw.println(usuarioReg[j] + ";" +fechaReg[j] + ";" +horasReg[j] + ";" +actividadReg[j]);
	                	}
	                	pw.close();
	                	
	                    break;

			                }
						}
			                    

					}
				}
			}
		}
				            

	scanner.close();
	archivo.close();
	archivoReg.close();
	}

	
}


	
	


