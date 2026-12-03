import java.util.ArrayList;
import java.util.Scanner;

public class NotasEstudiantes {
	
	static Double nota = 0.0;
	static final Scanner sc = new Scanner(System.in);
	static final ArrayList<Double> notas = new ArrayList<>();

	public static void main(String[] args) {
		
		
		
		int opcion = 0;
		

		do {
			iniciarMenu();
			opcion = sc.nextInt();
			
			sc.nextLine();
			
			switch(opcion) {
			
			case 1:
				agregarNotas();
				
				break;
				
			case 2:
				
				mediaNotas();
				
				break;
				 
			case 3:
				
				mostrarNotaMaxMin();
				
				break;
				
			case 4:
				
				eliminarNota();
				
				break;
				
			case 5:
				mostrarNotas();
				
				break;
				
			case 6:
				
				System.out.println("Hasta pronto.");
			}	
			
		} while (opcion != 6);
	
	}
	
	public static void iniciarMenu() {
		System.out.println("");
		System.out.println("=============================================");
		System.out.println("Elige opción:");
		System.out.println("1. Añadir notas");
		System.out.println("2. Calcular y mostrar el promedio");
        System.out.println("3. Mostrar la nota más alta y la más baja");
        System.out.println("4. Eliminar una nota");
        System.out.println("5. Mostrar todas las notas");
        System.out.println("6. Salir");
        System.out.println("=============================================");
        System.out.println("");
	}
	
	// CASO 1: AGREGAR NOTAS
	
	public static void agregarNotas() {
		
		System.out.println("Añade notas o pulsa 'Enter' para volver al menu");
		
		do {
		String entrada = sc.nextLine();
		
		
		if (entrada.isEmpty()) {
			break;
		}
		
		Double nota = Double.parseDouble(entrada);
		
		if (nota < 0 || nota > 10) {
			
			System.out.println("La nota no es válida. Introduzca de nuevo:");
			
		} else {
			
			notas.add(nota);
		}
		} while (true);
	}
	
	
	// CASO 2: MEDIA DE NOTAS
	
	public static void mediaNotas() {
		
		if (!notas.isEmpty()) {
			
			double suma = 0.0;
			
			for (double nota : notas) {
				
				suma += nota;
				
			}
			
			double media = suma / notas.size();
			
			System.out.println("La media es: " + media);
			
			return;
				
			} else {
				
				System.out.println("No has añadido ninguna nota.");
				
				return;
			}
	}
	
	// CASO 3: MOSTRAR MAX Y MIN NOTA
	
	public static void mostrarNotaMaxMin() {
		
		double notaMin = notas.get(0);
		double notaMax = notas.get(0);
		
		if (notas.isEmpty()) {
			
		    System.out.println("No has añadido ninguna nota.");
		    
		    return;
		}
		
		for (double n : notas) {
			
			if (n < notaMin) {
				notaMin = n;
			}
			else if (n > notaMax) {
				notaMax = n;
			}
		}
		
		System.out.println("La nota mayor es: " + notaMax + " y la nota menor es: " + notaMin);
		
		return;
		
		/* for (int i = 0; i < notas.size(); i++) {
		
		 if (notas.get(i) < notaMin) {
			
			notaMin = notas.get(i);
		} 
		
		else if (notas.get(i) > notaMax) {
			
			notaMax = notas.get(i); 
		} 
	} */
	}
	
	// CASO 4: ELIMINAR NOTA
	
	public static void eliminarNota() {
		
		System.out.println("Introduce la nota a eliminar");
		Double notaEliminada = sc.nextDouble();
		
		/* if (notas.contains(notaEliminada)) {
			
			notas.remove(notaEliminada);
		} 
		else { 
			System.out.println("La nota no existe");
		} */ 
		// Esto solo cuando quieras eliminar la primera que coincida con ese numero
		
				
		/* for(int i = 0; i< notas.size(); i++) {
			Double nota = notas.get(i);
			if (notaEliminada.equals(n)) {	
				// preguntar a victorichi (notas.removeAll(notas);)
			}
		} */
		
		return;
	}
	
	// CASO 5: MOSTRAR NOTAS
	
	public static void mostrarNotas() {
		
		System.out.println("Las notas son:");
		
		for (double notas : notas) {
			
			System.out.println(notas);
			
		}
		
		return;
	}
	

}
