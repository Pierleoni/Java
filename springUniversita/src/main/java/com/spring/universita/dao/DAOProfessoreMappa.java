package com.spring.universita.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



import com.spring.universita.entity.Professore;

public class DAOProfessoreMappa {
	Map<Integer, Professore> mappaProfessore = new HashMap<Integer, Professore>(); 
	
	// metodo per inserire un professore
	// restituisce un booleano e accetta come parametro un oggetto di Professore
	 public boolean inserisci(Professore p) {
		 // se la mappa contiene già l'id del professore
		 if(mappaProfessore.containsKey(p.getId())) {
			 // restituisco false
			 return false;
		 }
		 // altrimenti aggiungo l'id del professore come chiave e l'oggetto p come valore
		 mappaProfessore.put(p.getId(), p); 
		 // e restituisco true
		 return true; 
	 }
	 
	 
	 public Professore cercaPerId(int id) {
		 if(!mappaProfessore.containsKey(id)) {
			 throw new RuntimeException("Errore! L'id: " + id + " non è presente!");
		 }
		 return mappaProfessore.get(id); 
	 }
	 
	 // dichiaro metodo che mostra tutti i professori
	 // restituisce una Lista di professori
	 public List<Professore> selectAll(){
		 // istanzio un ArrayList di professori e lo inizializzo estraendo i valori dalla mappa
		 // e restituisco l'ArrayList
		 return new ArrayList<Professore>(mappaProfessore.values()); 	 
	 }
	 
	 // metodo per cancellare il professore a partire dal suo id
	 // accetta come parametro l'id e restituisce il professore cancellato
	 public Professore cancellaIlProf(int id) {
		 // rimuovo il professore dalla mappa tramite metodo remove e passando il parametro come argomento della funzione remove
		 // salvo questa operazione in una reference di Professore
		 Professore p = mappaProfessore.remove(id); 
		 
		 // restituisco l'oggetto di Professore
		 return p; 
	 }
	 
	 
	 
}
