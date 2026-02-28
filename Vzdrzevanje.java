/**
*
* Vmesnik, ki predpisuje vse obveznosti za električne in športne motorje
*
* @author Bernard Montanič
* @version V-33.5
*
*/

public interface Vzdrzevanje {
	
	/**
	*
	* Metoda za opravljanje servisa
	* @throws Exception Če je potrebno opraviti servis
	*
	*/
	void opraviServis() throws Exception;
}