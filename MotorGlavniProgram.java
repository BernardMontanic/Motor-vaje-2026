// Uvozimo paket razredov za delo z vhodno - izhodnimi napravami
import java.io.*;

// Uvozimo paket vseh razredov s sistemskimi pripomočki
import java.util.*;

/**
*
*Razred za prikaz delovanja objektno orientiranega programiranja
*
* @author Bernard Montanič
* @version V-36
*
*/
public class MotorGlavniProgram {
	
	// Lastnost za branje kode iz konzole - tipkovnice
	// Deklariramo lastnost in
	private static BufferedReader in;
	
	// Deklariramo lastnost - seznam objektov tipa motor
	private static ArrayList<Motor> seznamMotorjev;
	
	/**
	*
	* Glavna metoda programa, ki se zažene vedno ob zagonu.
	*
	* @param args Seznam argumentov iz ukazne vrastice
	*
	*/
	public static void main(String[] args) {
		
		// Izpišemo pozdrav v konzolo
		System.out.println("Sistem za upravljanje z motorji.");
		
		// Inicializiramo lastnost - seznam motorjev
		seznamMotorjev = new ArrayList<>();
		
		/** Preberemo znamko motorjev iz konzole **/
		
		// Inicializiramo lastnost in
		// Kot vhodni parameter prejme nov anonimni objekt InputStreamReader
		in = new BufferedReader(new InputStreamReader(System.in));
		
		// Poizkusimo prebrati iz tipkovnice
		try {
			// Zanka za branje iz konzole
			while (true) {
				System.out.print(" Vnesi znamko motorja (ali Enter za konec): ");
				String znamka = in.readLine();
				
				if (znamka.isEmpty()) { 
					break; // Izhod iz zanke, če ne vpišemo nič
				}

				System.out.print(" Izberi tip (1-Navaden, 2-Električni, 3-Športni): ");
				int tip = Integer.parseInt(in.readLine());

				if (tip == 2) {
					System.out.print("Vnesi zacetno baterijo (%): ");
					int bat = Integer.parseInt(in.readLine());
					System.out.print("Vnesi porabo baterije: ");
					double por = Double.parseDouble(in.readLine());
					seznamMotorjev.add(new ElektricniMotor(znamka, 0, por, bat));
				} 
				
				else if (tip == 3) {
					System.out.print("Vnesi kolicino goriva: ");
					double gor = Double.parseDouble(in.readLine());
					System.out.print("Vnesi porabo: ");
					double por = Double.parseDouble(in.readLine());
					seznamMotorjev.add(new SportniMotor(znamka, gor, por));
				} 
				
				else {
					System.out.print("Vnesi kolicino goriva: ");
					double gor = Double.parseDouble(in.readLine());
					System.out.print("Vnesi porabo: ");
					double por = Double.parseDouble(in.readLine());
					seznamMotorjev.add(new Motor(znamka, gor, por));
				}
			}
		}
		
		catch (Exception e) {
			System.out.println(e);
			
		}
		
	
		for (int c = 0; c < seznamMotorjev.size(); c++) {
			Motor m = seznamMotorjev.get(c);
			System.out.println(" Izpis objekta v seznamu ");
			System.out.println(" Testiranje motorja: " + m.znamka);
			
			try {
				// Posebni klici glede na tip
				if (m instanceof SportniMotor) {
					((SportniMotor) m).uporabiTurbo();
				} 
				
				else if (m instanceof ElektricniMotor) {
					((ElektricniMotor) m).polniBaterijo(10);
				}

				m.vzig();
				

				double ostanek;
				
					// Tesla uporabi svojo metodo vozi, ki odšteje baterijo
					ostanek = m.vozi(50); 
				 				
					System.out.println(" Znamka: " + m.znamka + " - Preostanek: " + ostanek);
				
				// Preverimo vmesnik Vzdrzevanje
				if (m instanceof Vzdrzevanje) {
					((Vzdrzevanje) m).opraviServis();
				}
				
				// Preverimo vmesnik za polnjenje
				if (m instanceof Polnjenje) {
					((Polnjenje) m). opraviPolnjenje();
				}
			}	
			 		
			catch (Exception e) {
				System.err.println(" Napaka pri skupni voznji: " + e.getMessage());
			}
		}
	}
}	