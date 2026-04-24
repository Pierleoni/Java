package traghetto;

import java.util.LinkedList;
import java.util.List;

public class Biglietteria {
	List<Tariffabile> lista = new LinkedList<Tariffabile>();
	private double cassa;
	public Biglietteria(double cassa) {
		
		this.cassa = cassa;
	} 
	
	
	public void aggiungiInCoda(Tariffabile t) {
		lista.add(t);
		System.out.println("Elemento aggiunto alla lista.");
	}
	
	public Tariffabile riceviPagamento() {
		Tariffabile t = lista.remove(0); 
		cassa +=t.calcolaTariffa(); 
		return t; 
	}


	public double getCassa() {
		return cassa;
	}
	
	
}
