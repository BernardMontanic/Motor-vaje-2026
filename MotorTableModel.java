// Uvozimo vse razrede za delo z GUI
import java.util.*;
import javax.swing.table.*;
import java.util.ArrayList.*;

/**
*
* Razred za delo s tabelo motorjev
* Razširja privzeti razred tabele
*
* @author Bernard Montanič
* @version V-36
*
*/

public class MotorTableModel extends DefaultTableModel {
	
	private ArrayList<Motor> seznamMotorjev = new ArrayList<>();
	
	/**
	*
	* Konstruktor, ki ustvari tabelo seznama motorjev
	*
	*/
	public MotorTableModel() {
		
		// Pokličemo konstruktor nadrazreda
		super();
		
		// Dodamo stolpce v tabelo
		addColumn("Znamka");
		addColumn("Poraba");
		addColumn("Tip motorja");
		addColumn("Lastnost");
		
		
	}
	
	/**
	*
	* Javna metoda, ki doda motor v tabelo
	* @param ps Objekt Motor (športni ali električni, ki ga dodamo v tabelo
	*
	*/
	
	public void addMotor(Motor ps) {
		seznamMotorjev.add(ps);
		String podatekOPorabi;

		// Preverimo, če je motor električni
		if (ps instanceof ElektricniMotor) {
			// Ker je električni, vzamemo nivo baterije
			podatekOPorabi = (int)ps.getPoraba() + " % baterije"; 
		} 
		
		else {
			// Sicer izpišemo klasično porabo goriva
			podatekOPorabi = ps.getPoraba() + " l/100km";
		}
		
		// Ustvarimo seznam nizov, ki predstavlja vrstico tabele
		Object[] vrstica = new Object[] {
			ps.getZnamka(), 
			podatekOPorabi,
			ps.getTip(), 
			ps.getLastnost(),
		};	
			
		addRow(vrstica);
		
	}
	
	public Motor getMotorAt(int index) {
		// Izbere modele v ArrayList<Motor>, kjer so shranjeni objekt
		return seznamMotorjev.get(index);
	}
}