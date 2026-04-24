package designPattern.composite;

import java.util.ArrayList;
import java.util.List;

public class Zona extends SettoreComponent {
	private List<Posto> posti = new ArrayList<Posto>(); 
	

	public Zona(int id,List<Posto> posti) {
		super(id);
		this.posti = posti;
	}

	
	
	public List<Posto> getPosti() {
		return posti;
	}



	@Override
	public void add(SettoreComponent sc) throws LeafException {
		if(this instanceof Zona) {
			throw new LeafException("Errore! La zona non può aggiungere zone o posti"); 
			
		}
	}



	@Override
	public boolean removeSettore(SettoreComponent sc) throws LeafException{
		if(this instanceof Zona) {
			throw new LeafException("Errore! La zona non può rimuovere zone o posti"); 
			
		}
		return false;
	}

	
	public void addPosto(Posto p) {
		if(p==null) {
			throw new NullPointerException("Errore! Il posto aggiunto non è valido"); 
		}
		this.getPosti().add(p); 
		System.out.println("Posto aggiunto: " + p);
	}
	
	public boolean removePosto(Posto p) {
		if(!posti.contains(p)) {
			throw new IllegalArgumentException("Errore! Il posto non è nella lista"); 
			
		}
		
		return this.getPosti().remove(p); 
	}


	


}
