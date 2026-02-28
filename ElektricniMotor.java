/**
*
* Razred za prikaz uporabe dedovanja
* Razširja osnovni razred Motor
*
* @author Bernard Montanič
* @version V-36
*
*/
public class ElektricniMotor extends Motor implements Vzdrzevanje, Polnjenje {
	
	// Vse lastnosti in atributi iz razreda se prenesejo
	// Deklariramo dodatne lastnosti, ki so skupne le električnim motorjem
	
	private int nivoBaterije;
	
	/**
	*
	* Konstruktor za inicializacijo novega električnega motorja
	*
	* @param z Znamka
	* @param b Baterija - odstotek napoljnjenosti
	*
	*/
	public ElektricniMotor(String z, double g, double p, int b) {
		
		// Kličemo konstruktor nadrazreda
		super(z, g, p);
		this.nivoBaterije = b;
		
	}
	
	public double vozi(int km) throws Exception {
        if (!jeVzgan) throw new Exception(" Tesla ni vzgana! ");
        
        // Predpostavimo, da poraba p pomeni % baterije na 10 km
        int porabaBaterije = (int)(porabaGorivaNa100Km * km / 100); 
        
        if (nivoBaterije >= porabaBaterije) {
            nivoBaterije -= porabaBaterije;
            System.out.println(" Z elektricnim motorjem " + znamka + " se peljes " + km + " km. ");
        } 
		
		else {
            nivoBaterije = 0;
            jeVzgan = false;
            throw new Exception(" Baterija pri motorju " + znamka + " je prazna! ");
        }
        return nivoBaterije; // Vrne preostanek % baterije
    }
	
	/**
	*
	* Metoda polnjena baterije
	* @param o Odstotki
	* @return int Končni nivo baterije
	*
	*/
	
	public int polniBaterijo(int odstotki) {
		this.nivoBaterije += odstotki;
		if (this.nivoBaterije > 100) {
			this.nivoBaterije = 100;
		}
		
		System.out.println(" Baterija je napolnjena na: " + nivoBaterije + " % ");
		return this.nivoBaterije;
		}
		
	public void opraviPolnjenje() throws Exception {
		this.polniBaterijo(20);
		System.out.println(" Polnjenje uspešno zaključeno. ");
	}	
	
	public void opraviServis() throws Exception {
		System.out.println(" Servisni pregled baterijskih celic SOH, SOC. ");
	}
	
	public double voziElektricno(int km) {
		if (jeVzgan) {
			// Izračun porabe: 1% baterije na 5 km
			int poraba = km / 5;
			this.nivoBaterije -= poraba;
			if (this.nivoBaterije < 0) this.nivoBaterije = 0;
			System.out.println(" Z elektricnim motorjem " + znamka + " se peljes " + km + " km.");
		} 
		
		else {
			System.out.println(" Tesla ni vzgana! ");
		}
		return (double)this.nivoBaterije; // Vrnemo double, da se ujema z ostalimi
	}
	
	public String getLastnost() {
		// Vrne tvoj nivoBaterije
		return nivoBaterije + " % napolnjenost";
	}
	
	public String getTip() { return "Električni"; }
 }