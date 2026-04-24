package carello.eCommerce;

import java.util.ArrayList;
import java.util.List;

public class Carello {
	
	List<Prodotto> carello = new ArrayList<Prodotto>(); 
	
	public void addProdotto(Prodotto p) {
		
			
			if(carello.contains(p)) {
				for (Prodotto prodotto: carello) {
					
					prodotto.setQuantita(prodotto.getQuantita()+1);
				}
			}else {
				carello.add(p); 
			}
		
		System.out.println(carello);
	}
	
	
	public void rimuovereProdotto(Prodotto p) {
		
			if(carello.contains(p) && p.getQuantita()>1) {
				for (Prodotto prodotto : carello) {
					
					prodotto.setQuantita(prodotto.getQuantita()-1);
				}
			}else {
				carello.remove(p); 
			}
		
		System.out.println(carello);
	}
	
	public int TotProdottiAcquistati() {
		int tot = 0; 
		for (Prodotto prodotto : carello) {
			tot+=prodotto.getQuantita(); 
			
		}
		return tot; 
	}
	
	public double calcolaTotaleProdotti() {
		int totale = 0; 
		for (Prodotto prodotto : carello) {
			totale+= prodotto.getQuantita() * prodotto.getPrezzo(); 
		}
		return totale; 
	}
	
	
	public void stampaCarello() {
		for (Prodotto prodotto : carello) {
			System.out.println(prodotto);
		}
	}

}
