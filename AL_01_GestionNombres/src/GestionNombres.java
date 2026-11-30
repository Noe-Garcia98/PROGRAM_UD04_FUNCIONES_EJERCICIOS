import java.util.ArrayList;
import java.util.Scanner;


public class GestionNombres {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		ArrayList<String> nombres = new ArrayList<>();
		
		String nomPersona = "";
		
		System.out.println("Añade nombres al array");
		

			
			nomPersona = sc.nextLine();
			
			nombres.add(nomPersona);
			
			nomPersona = sc.nextLine();
			
			nombres.add(nomPersona);
			
			nomPersona = sc.nextLine();
			
			nombres.add(nomPersona);
		
		

		
		System.out.println("Los nombres añadidos son:");
		
		for (String nombre : nombres) {
			System.out.println(nombre);
		}
		
		System.out.println("Elimina nombres del array");
		String eliminarNomPers = sc.nextLine();
		
		for (int i = 0; i < nombres.size(); i++) {
			
			if (eliminarNomPers.equals(nombres.get(i))) {
				
				nombres.remove(i);
				i--;
				
			}
		}
		
		System.out.println("Los nombres actuales son:");
		
		for (String nombre : nombres) {
			System.out.println(nombre);
		}
		
		System.out.println("El toal de nombres es: " + nombres.size());
		
		sc.close();

	}

}
