/**
*
* Vmesnik, ki predpisuje vse obveznosti za električne motorje
*
* @author Bernard Montanič
* @version V-34.6
*
*/

public interface Polnjenje {
	
	/**
	*
	* Metoda za opravljanje ponjenje motorja
	* @throws Exception Ce je potrebno polnjenje
	*
	*/
	void opraviPolnjenje() throws Exception;
}