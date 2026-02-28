// Uvozimo vse razrede za delo z GUI
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
*
*Razred za prikaz delovanja grafičnega uporabniškega vmesnika
*
* @author Bernard Montanič
* @version V-36
*
*/

public class MotorGUI extends JFrame implements ActionListener {
	
	// Deklariramo lastnosti - elemente GUI
	private JPanel povrsinaPanel;
	private JTextField znamkaTextField;
	private JTextField porabaTextField;
	private JTextField nivoBaterijeTextField;
	private JButton dodajSportniMotorButton;
	private JButton dodajElektricniMotorButton;
	private JButton vzigButton;
	private JButton voziButton;
	private JTable tabela;
	
	private MotorTableModel modelTabele;
	
	
	/**
	*
	* Glavna metoda programa, ki se zažene vedno ob zagonu
	*
	* @param args Seznam argumetnov iz ukazne vrstice
	*
	*/
	public static void main(String[] args) {
		
		System.out.println("Zaganjam GUI ...");
		
		// Ustvarimo objekt  tipa MotorGUI
		MotorGUI m = new MotorGUI();
	}
	
	/**
	*
	* Konstruktor, ki postavi osnovne lastnosti okna
	*
	*/
	public MotorGUI() {
		
		// Pokličemo konstruktor nadrazreda
		super("Upravljanje z motorji");
		
		// Nastavimo obnašanje križca (X v oknu), da se ob kliku nanj zapre aplikacija
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		// Nastavimo začetno velikost
		setSize(800, 600);
		
		/** Inincializiramo elemente GUI **/
		povrsinaPanel = new JPanel();
		
		// Ustvarimo vnosno polje - znamka - 20 znakov
		znamkaTextField = new JTextField(20);
		povrsinaPanel.add(new JLabel("Vnesi znamko motorja"));
		povrsinaPanel.add(znamkaTextField);
						
		// Ustvarimo vnosno polje - poraba goriva
		porabaTextField = new JTextField(20);
		povrsinaPanel.add(new JLabel("Vnesi porabo goriva"));
		povrsinaPanel.add(porabaTextField);
		
		// Ustvarimo vnosno polje - kapaciteta baterije
		nivoBaterijeTextField = new JTextField(20);
		povrsinaPanel.add(new JLabel("Vnesi nivo napolnjenosti baterije"));
		povrsinaPanel.add(nivoBaterijeTextField);
		
		// Dodamo gumbe za dodajanje vrste motorjev na seznam
		dodajSportniMotorButton = new JButton("Dodaj športni motor");
		dodajSportniMotorButton.addActionListener(this);
		povrsinaPanel.add(dodajSportniMotorButton);
		
		dodajElektricniMotorButton = new JButton("Dodaj elekrtični motor");
		dodajElektricniMotorButton.addActionListener(this);
		povrsinaPanel.add(dodajElektricniMotorButton);
		
		// Dodamo gumbe za spreminjanje lastnosti objektov
		vzigButton = new JButton("Vžgi izbran motor");
		vzigButton.addActionListener(this);
		povrsinaPanel.add(vzigButton);
		
		voziButton = new JButton("Peljaj motor (10km)");
		voziButton.addActionListener(this);
		povrsinaPanel.add(voziButton);
		
		// Dodamo tabelo motorjev
		modelTabele = new MotorTableModel();
		this.tabela = new JTable(modelTabele);
		JScrollPane drsnik = new JScrollPane(tabela);
		povrsinaPanel.add(drsnik);
		
		// Dodamo površino na okno
		add(povrsinaPanel);
		
		// Prikažemo okno
		setVisible(true);
	}
	
	/**
	*
	* Metoda, ki jo predpisuje vmesnik ActionListener
	* Se kliče vedno, ko je pritisnjen nek gumb
	* @param e Dogodek ob kliku
	*
	*/
	public void actionPerformed(ActionEvent e) {
		String znamka = znamkaTextField.getText();

		if (e.getSource() == dodajSportniMotorButton) {
			// Preberemo porabo iz polja
			double poraba = Double.parseDouble(porabaTextField.getText());
			
			// Ustvarimo objekt (znamka, gorivo, poraba)
			SportniMotor sm = new SportniMotor(znamka, 0.0, poraba);
			modelTabele.addMotor(sm);
		}
			
		 else if (e.getSource() == dodajElektricniMotorButton) {
			
			// Preberemo vrednost iz polja za baterijo
			double baterija = Double.parseDouble(nivoBaterijeTextField.getText());
			
			// Konstruktor: ElektricniMotor(znamka, gorivo, poraba, nivoBaterije)
			// 	Tu izberemo porabo glede na tip motorja
			ElektricniMotor em = new ElektricniMotor(znamka, 0.0, baterija, (int)baterija);
			modelTabele.addMotor(em);
		}
		
		// Povezava bumbov z metodami iz razreda Motor preko getSelectedRow
		if (e.getSource() == vzigButton) {
			int vrstica = tabela.getSelectedRow();
			if (vrstica != -1) {
				// Dobimo motor iz seznama v modelu tabele
				Motor m = modelTabele.getMotorAt(vrstica);
				m.vzig(); // Pokličemo metodo za vžig
				modelTabele.fireTableDataChanged(); // Osvežimo prikaz
				JOptionPane.showMessageDialog(this, "Motor znamke " + m.getZnamka() + " je uspešno vžgal!");
			}
		} else if (e.getSource() == voziButton) {
			int vrstica = tabela.getSelectedRow();
			if (vrstica != -1) {
				Motor m = modelTabele.getMotorAt(vrstica);
				try {
					m.vozi(10); // Pokličemo metodo za vožnjo
					modelTabele.fireTableDataChanged();
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(this, ex.getMessage());
				}
			}
		}
	}
}