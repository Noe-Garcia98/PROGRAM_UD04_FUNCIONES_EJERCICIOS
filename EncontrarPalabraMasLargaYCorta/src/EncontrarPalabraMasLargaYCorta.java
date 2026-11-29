
public class EncontrarPalabraMasLargaYCorta {

	public static void main(String[] args) {
		
		String[] palabras = {"Tomeu", "calabaza", "gato", "zapato", "esternocleidomastoideo", "pluscuamperfecto", "luna", "supercalifragilisticoespialidoso"};
		
		mostrarPalabra(palabras);

	}
	
	public static void mostrarPalabra (String[] palabras) {
		
		int maxlong = 0;
		int minlong = palabras[0].length();
			
		
		for (String palabra : palabras) {
			
			if (palabra.length() > maxlong) {
				
				maxlong = palabra.length();
			}
			
			if (palabra.length() < minlong) {
				
				minlong = palabra.length();
				
			}
		}
		
		int cantLargas = 0;
		int cantCortas = 0;
		
		for (String palabra : palabras) {
			
			if (palabra.length() == maxlong) {
				
				cantLargas++;
			} 
				else if (palabra.length() == minlong) {
					
					cantCortas++;
			}
		}
		
		String[] palabrasLargas = new String[cantLargas];
		String[] palabrasCortas = new String[cantCortas];
		
		int posicionLargas = 0;
		int posicionCortas = 0;
		
		for (String palabra : palabras) {
			
			if (palabra.length() == maxlong) {
				
				palabrasLargas[posicionLargas] = palabra;
				
				posicionLargas++;
			}
			else if (palabra.length() == minlong) {
				
				palabrasCortas[posicionCortas] = palabra;
				
				posicionCortas++;
			}
		}
		System.out.println("Las palabras mas largas son");
		
		for (String palabra : palabrasLargas) {
			
			System.out.println(palabra);
		}
		
		System.out.println("Las palabras mas cortas son");
		
		for (String palabra : palabrasCortas) {
			
			System.out.println(palabra);
		}
	}
}
