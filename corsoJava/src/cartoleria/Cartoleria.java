package cartoleria;

import java.util.ArrayList;

public class Cartoleria {
	// questa classe ha come attributo un arrayList di prodotti
	private ArrayList<Prodotto> listaProdotti;

	public Cartoleria() {
		// siccome quando nasce la cartoleria non ha prodotti in catalogo 
		// nel costruttore prendo un arrayList vuoto 
		this.listaProdotti  = new ArrayList<Prodotto>() ;
	}
	
	//	1. aggiungo un prodotto alla lista di prodotti
	// questa funzione accetta un oggetto di prodotto come parametro in input
	public void addProdotto(Prodotto prodotto) {
		// richiama la lista di prodotti 
		//tramite il .add aggiunge il prodotto passato come argomento 
		this.listaProdotti.add(prodotto); 
	}
	
	// 3. Funzione che gestisce la somma dei costi totali dei singoli articoli
	public double costoTotale() {
		// dichiaro una variabile double inizializzata a zero
		// questa variabile serve come risultato della somma dei costi sui singoli prodotti
		double res = 0; 
		// itero sulla listaProdotti: 
		// inizializzo un contatore a 0 
		// finche il contatore è minore della lunghezza dell'arrayList
		// aggiorno il contatore
		for (int i = 0; i < listaProdotti.size(); i++) {
			// estraggo tutti gli elementi della lista e accedo al metodo getCosto()
			// e sommo per la variabile res 
			res+= listaProdotti.get(i).getCosto();
		}
		// ritorno il valore di res aggiornato 
		return res; 
		
		
	}
	
	public double ricaviTotali() {
		double result = 0; 
		for (int i = 0; i < listaProdotti.size(); i++) {
			result += listaProdotti.get(i).getCosto(); 
		}
		return result; 
	}
	
	// 2. Stampo l'elenco di articoli in magazzino  
	@Override
	public String toString() {
		
		return "Cartoleria :{ listaProdotti : " + listaProdotti + "costo totale dei prodotti: " +  costoTotale() + "totale dei ricavi: " + ricaviTotali() +  "}";
	}
	
	
}
