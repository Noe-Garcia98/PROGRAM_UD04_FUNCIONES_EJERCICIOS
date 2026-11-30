import java.util.ArrayList;
import java.util.Scanner;

public class NotasEstudiantes {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<Integer> notas = new ArrayList<>();
		
		System.out.println("Agrega notas de alumnos (introduce -1 para terminar):");
		
		while (true) {
			
			Integer nota = sc.nextInt();
			
			if (nota == -1) {
				
				break;
			}
			
			else if (nota < 0 || nota > 10) {
				
				System.out.println("La nota no es válida. Introduzca de nuevo:");
				
			} else {
				
				notas.add(nota);
			}
		}
	
		

	}

}
