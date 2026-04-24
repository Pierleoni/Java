package prenotazioneVoli;


// Dichiaro classe Assegnatore 
public class Assegnatore {
//	Dichiaro attributo inizializzato a 20 
	private int postiDisp = 20;

	// metodo getter dell'attributo
	public int getpostDisp() {
		return postiDisp;
	} 
	
	
	// metodo setter dell'attributo 
	public void setPostiDisp(int postiDisp) {
		this.postiDisp = postiDisp;
	}


	// metodo sincronizzato poiché condiviso tra i vari oggetti di Cliente
	public synchronized void assegnaPosti(String cliente, int numPosti) {
		 // se il numero di posti che il cliente vuole prenotare è minore o uguale al totale die posti disponibili
		if (numPosti <= postiDisp) {
			// uso il setter e come argomento ci passo il risultato della sottrazione tra il numero di posti disponibili totali e il numero di posti passati come parametro della funzione 
			this.setPostiDisp(postiDisp - numPosti);  
			System.out.println(cliente + " ha prenotato " + numPosti + " posti");
			System.out.println("Totale dei posti disponibili dopo la prenotazione: " + getpostDisp());
		}else if (numPosti>postiDisp || numPosti <=0 ) {
			throw new PostiNonDispException();
		}
	}

	@Override
	public String toString() {
		return "Assegnatore :{ posti disponibili : " + getpostDisp() + "}";
	}
	
	
}
