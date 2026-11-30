import java.util.ArrayList;
import java.util.Scanner;

public class NotasEstudiantes {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<Integer> notas = new ArrayList<>();
		
		int opcion = 0;
		int nota;

		do {
			iniciarMenu();
			opcion = sc.nextInt();
			sc.nextLine();
			switch(opcion) {
			
			case 1:
				System.out.println("Añade notas:");
				
				do {
				String entrada = sc.nextLine();
				
				if (entrada.isEmpty()) {
					break;
				}
				
				nota = Integer.parseInt(entrada);
				
				if (nota < 0 || nota > 10) {
					
					System.out.println("La nota no es válida. Introduzca de nuevo:");
					
				} else {
					
					notas.add(nota);
				}
				} while (true);
				
				break;
				
			case 2:
				
				
				
				
			}
			
			
		} while (opcion != 6);
	
		

	}
	
	public static void iniciarMenu() {
		
		System.out.println("Elige opción:");
		System.out.println("1. Añadir notas");
		System.out.println("2. Calcular y mostrar el promedio");
        System.out.println("3. Mostrar la nota más alta y la más baja");
        System.out.println("4. Eliminar una nota");
        System.out.println("5. Mostrar todas las notas");
        System.out.println("6. Salir");
	}

}
