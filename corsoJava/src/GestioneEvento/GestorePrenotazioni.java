package GestioneEvento;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class GestorePrenotazioni {
	private ArrayList<Posto> location; 
	private TreeMap<LocalDate, Evento> eventi; 
	
	public GestorePrenotazioni(int postiLiberi) {
		
		
		this.location = new ArrayList<Posto>(); 
		this.eventi = new TreeMap<LocalDate, Evento>();
	}
	public ArrayList<Posto> getLocation() {
		return location;
	}
	public void setLocation(ArrayList<Posto> location) {
		this.location = location;
	}
	public TreeMap<LocalDate, Evento> getEventi() {
		return eventi;
	}
	public void setEventi(TreeMap<LocalDate, Evento> eventi) {
		this.eventi = eventi;
	}
	
	
	
	public  void creaEvento(String nome, LocalDate data) throws DateNotComparable {
		if (nome.equals("") && data == null ) {
			throw new NullPointerException(); 
		}
		if (data.isBefore(LocalDate.now())) {
			throw new DateNotComparable();
		}
		if(!(location.size()<=0)) {
			// TODO: implementare eccezzione
		}
		Evento ev = new Evento(nome, data, false, 0);
		
		eventi.put(ev.getData(), ev); 
	}
	
	public void aggiungiPrenotazione(LocalDate data, int numeroPosti, String email) throws DateNotComparable {
		if (data == null && numeroPosti <=0 && email.equals("")) {
			throw new IllegalArgumentException();
		}
		if (data.isBefore(LocalDate.now())) {
			throw new DateNotComparable();
		}
		
		 
		
	}
	

}
