package rubrica;

import java.util.ArrayList;

public class Rubrica {
	private ArrayList<Contatto> contatti;
	private final int capacity = 20; 

	public Rubrica() {
		
		this.contatti = new ArrayList<Contatto>(capacity);
	} 
	
	// 1. Inserisci contatto
	public void addContatto(Contatto contatto) {
		this.contatti.add(contatto); 
	}
	// 2. Mostra contatto 
	public Contatto showContact(int indexContatto) {
		try {
			return this.contatti.get(indexContatto); 
		}catch(Exception e){
			return null;
		}
	}

	
	
	// 3. Stampa i contatti
	public void stampaContatti() {
			
		for (int i = 0; i < contatti.size(); i++) {
			System.out.println(contatti.get(i));
			
		}
		
		
	}
	
	// 4. Mostra il numero dei contatti registrati
	public int mostraNumeriContatto() {
		return this.contatti.size(); 
	}

	
	// 5. Mostra numero di posti liberi 
	
	public int mostraPostiLiberi() {
		return this.capacity - this.contatti.size(); 
	}
	
	@Override
	public String toString() {
		return "Rubrica=[contatti=" + contatti + "]";
	}
	
	
	
}
