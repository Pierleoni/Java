package esempi.java;

import java.util.HashMap;
import java.util.Map;

public class Universita {
	
	private Map<String, Studente> mappaStudenti = new HashMap<String, Studente>(); 
	
	private Map<String, Professore> mappaProfessori = new HashMap<String, Professore>();

	public Map<String, Studente> getMappaStudenti() {
		return mappaStudenti;
	}

	public Map<String, Professore> getMappaProfessori() {
		return mappaProfessori;
	}
	
	// metodo che aggiunge uno Studente alla mappa
	public void iscrizione (Studente s){
		// Se l'eta dello studente è minore di 18 anni
		if(s.calcolaEta()<18) {
			// Innalzo una eccezzione 
			throw new IllegalArgumentException("Errore! Lo studente non può iscriversi all'ateneo");
		}
		// Se mappaStudenti contiene già il numero di matricola 
		if(mappaStudenti.containsKey(s.getMatricola())) {
			// Innalzo l'eccezzione personalizzata 
			throw new DuplicateObjectException(); 
			 
		}
		// In caso contrario aggiungo il numero di matricola come chiave alla mappa 
		// E l'oggetto studente come valore della chiave
		 mappaStudenti.put(s.getMatricola(), s); 
		 
		 
	}
	
	
	// metodo per assumere una docente universitario
	// prende come parametro un oggetto Professore in input
	public void assunzione(Professore p) {
		
		if(p.calcolaEta()<30) {
			throw new IllegalArgumentException("Errore! Il professore non può essere assunto."); 
		}
		if(mappaProfessori.containsKey(p.getCf()))
			throw new DuplicateObjectException(); 
		
		mappaProfessori.put(p.getCf(), p); 
		
		
	}
	
	
	
	
	
	
}
