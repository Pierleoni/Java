package politicheDiSconto;

import java.util.ArrayList;
import java.util.List;

public class Carello {
	
	private List<Prodotto> listaProdotti = new ArrayList<Prodotto>();
	private Sconto sc; 
	
	
	

	public Carello(Sconto sc) {
		
		this.sc = sc;
	}

	public List<Prodotto> getListaProdotti() {
		return listaProdotti;
	}

	// dichiaro metodo booleano che accetta come parametro di input un oggetto di Prodotto
	public boolean addProdotto(Prodotto prodotto) {
		// dichiaro flag booleano 
		boolean isAggiunto = false; 
		// se l'oggetto di prodotto non è null
		if(!(prodotto.equals(null))) {
			// aggiungo il prodotto all'ArrayList 
			listaProdotti.add(prodotto); 
			// cambio il flag da false a true
			isAggiunto = true; 
			// e lo restituisco
			return isAggiunto; 
			
		}else {
			// altrimenti flag rimane false
			isAggiunto = false;
			// e lo restituisco 
			return isAggiunto; 
		}
		
	}
	
	// dichiaro metodo double per calcolare il totale dei prodotti presenti nel carello
	public double calcolaTotale() {
		// dichiaro variabile double inizializzata a 0
		double tot = 0; 
		// Itero su ciascun elemento della listaProdotti
		for (Prodotto prodotto : listaProdotti) {
			// Per ciascun prodotto presente nella lista prendo il prezzo unitario e lo sommo alla variabile tot
			tot +=prodotto.getPrezzoUnitario()*prodotto.getQuantita(); 
			
		}
		// restituisco il totale aggiornato 
		return tot - (tot*sc.calcolaSconto()); 
	}
	
	@Override
	public String toString() {
		return "Carello :{ Lista dei prodotti : " + getListaProdotti() + "}";
	} 
	
	
	
	

}
