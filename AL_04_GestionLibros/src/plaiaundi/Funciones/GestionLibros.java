package plaiaundi.Funciones;
import java.util.ArrayList;
import java.util.Scanner;

public class GestionLibros {
	
	static final ArrayList<String> libros = new ArrayList<>();
	static final Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		
		System.out.println("Gestión de libros");
		
		int opcion = 0;
		
		do {
			
			iniciarMenu();
			
			opcion = sc.nextInt();
			
			sc.nextLine();
			
			switch (opcion) {
			
				case 1: 
					añadirLibro();
					
					break;
					
				case 2:
					ordenarLibros();
					
					break;
					
				case 3: 
					contarPorLetra();
					
					break;
					
				case 4:
					buscarLibro();
					
				case 5: 
					System.out.println("¡Chau!");
					
					break;
					
				default:
					System.out.println("Número no válido");
					
					break;
			}
		
		} while (opcion != 5);
		
	}
	
	// MOSTRAR MENÚ
	
	public static void iniciarMenu() {
		System.out.println("");
		System.out.println("=============================================");
		System.out.println("Elige opción:");
		System.out.println("1. Añadir títulos de libros");
		System.out.println("2. Mostrar títulos ordenados alfabéticamente");
        System.out.println("3. Contar títulos de libros por letra");
        System.out.println("4. Buscar título de libro específico");
        System.out.println("6. Salir");
        System.out.println("=============================================");
        System.out.println("");
	}
	
	// CASO 1: AÑADIR TITULOS DE LIBROS
	
	public static void añadirLibro() {
		
		System.out.println("Añade notas o pulsa 'Enter' para volver al menu");
		
		do {
			
			String libro = sc.nextLine().trim();
		
			if (libro.isEmpty()) {
				break;
			}
			
			libros.add(libro);

		} while (true);
		
	}
	
	// CASO 2: ORDENAR LIBROS
	
		public static void ordenarLibros() {
			
			System.out.println("Añade notas o pulsa 'Enter' para volver al menu");
			
			if (libros.isEmpty()) {
				
				System.out.println("No hay títulos de libros introducidos");
				
				return;
			}
				
				// ArrayList<String> librosOrdenados = new ArrayList<>(libros); // clonamos el array libros
				
				for (int posLibro = 0; posLibro < libros.size(); posLibro++) { // seleccionamos la posicion del libro 
					
					for (int posNueva = posLibro + 1; posNueva < libros.size(); posNueva++) { // compara el libro seleccionado con los libros que se encuentran en las posiciones posteriores.
						
						if (libros.get(posLibro).compareToIgnoreCase(libros.get(posNueva)) > 0) {
							
							String posActual = libros.get(posNueva);
							
							libros.set(posLibro, libros.get(posNueva));

				            libros.set(posNueva, posActual);
							
						}
					}
					
					
			}
			
		}

}
