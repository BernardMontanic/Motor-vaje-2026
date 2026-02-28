/**
*
* Razred za prikaz uporabe dedovanja
* Razširja osnovni razred Motor
*
* @author Bernard Montanič
* @version V-36
*
*/
public class SportniMotor extends Motor implements Vzdrzevanje {
	
	// Vse lastnosti in atributi iz razreda se prenesejo
	// Deklariramo dodatne lastnosti, ki so skupne le športnim motorjem
	
	private boolean dodatnaMoc;
	
	
	/**
	*
	* Konstruktor za inicializacijo novega električnega motorja
	*
	* @param z Znamka
	* @param g Gorivo
	* @param p Poraba
	*
	*/
	public SportniMotor(String z, double g, double p) {
		
		// Kličemo konstruktor nadrazreda
		super(z, g, p);
		this.dodatnaMoc = true;
		
	}
	
	/**
	*
	* Metoda za uporabo turbota
	*
	* @throws Exception Ce turbo ne deluje
	*
	*/
	
	public void uporabiTurbo() throws Exception {
		
		if(!jeVzgan) {
			throw new Exception(" Motor " + znamka + " mora delovati, da turbo deluje. ");
		}
		
		if(dodatnaMoc) {
			throw new Exception(" Turbo pri motorju " + znamka + " je začel delovati. ");
		}
		
		else {
			System.out.println(" Turbo dosegel polno obremenitev. ");
			
		}

	}	
	
	public void opraviServis() throws Exception {
		System.out.println(" Servisni pregled motorja po vsaki dirki. ");
	}
	
	public String getLastnost() {
		// Preverimo, če ima dodatno moč
		if (dodatnaMoc) {
			return "Ima dodatno moč (Turbo)";
		} else {
			return "Brez dodatne moči";
		}
	}
	
	public String getTip() { return "Športni"; }
}