/**
*
*Razred za delo z motorji
*
* @author Bernard Montanič
* @version V-36
*/
public class Motor {
	
	// Deklariramo LASTNOSTI
	protected String znamka;
	protected double trenutnaKolicinaGoriva;
	protected boolean jeVzgan;
	protected double porabaGorivaNa100Km; // Litri na 100 prevoženih km
	
	/**
	*
	* Konstruktor za inicializacijo motorja
	*
	* @param z 		Znamka motorja
	* @param gorivo Trenutna količina goriva v litrih
	* @param poraba Povprečna poraba v l/100km
	*
	*/
	public Motor(String z, double gorivo, double poraba) {
		
		// Izpišemo podatke o motorju
		System.out.println("ustvarjam motor " + z + " z trenutno količino goriva " + gorivo + " litrov in povprečno porabo " + poraba + "l/100km.");
		
		// Inicializiramo lastnosti
		this.znamka = z;
		this.trenutnaKolicinaGoriva = gorivo;
		this.porabaGorivaNa100Km = poraba;
		this.jeVzgan = false;
	}
	
	/**
	*
    * Metoda za vžig motorja
	*
    */
    
	public void vzig() {
        if (!jeVzgan) {
            jeVzgan = true;
            System.out.println("Motor " + znamka + " je vžgal. ");
        } 
		
		else {
            System.out.println("Motor že teče.");
        }
    }
	
	/**
	*
	* Metoda za vožnjo z motorjem
	*
	* @param km      Število km, ki jih želim prevoziti
	* @return double Preostanek goriva
	* @throws Exception V primeru, da motor ni vžgan, vrže izjemo
	*
	*/

	public double vozi (int km) throws Exception {
		
		// Če motor laufa
		if(jeVzgan) {
			
			// Izračunamo porabo tako, da nam da porabo na 1 km, ter nato pomnožimo z prevoženimi km
			double potrebnaKolicina = (porabaGorivaNa100Km / 100) * km;
			
			if(trenutnaKolicinaGoriva >= potrebnaKolicina) {
				trenutnaKolicinaGoriva -= potrebnaKolicina;
				// Izpis
				System.out.println(" Z motorjem " + znamka + " se vozim " + km + " km. Porabljeno je " + potrebnaKolicina + " l. " );
			}
			
			// Če ni dovolj goriva za celotno pot
			else {
				trenutnaKolicinaGoriva = 0;
				jeVzgan = false;
				throw new Exception(" Ni dovolj goriva v motorju " + znamka + " za celotno pot! ");
			}
			
			return trenutnaKolicinaGoriva;
		}
		
		// Sicer, če je motor ugasnjen
		else {
			
			// Vrže izjemo
			throw new Exception(" Motor ni vžgan. ");
		}
	}	
		
	public double getPoraba() {
		return porabaGorivaNa100Km;
	}
	
	public String getZnamka() { return znamka; }
	public String getTip() { return ""; }
	public String getLastnost() { return ""; }
	
}