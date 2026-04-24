package com.spring.utenti.service;




import java.util.List;

import java.util.stream.Collectors;

import com.spring.utenti.dao.DAOUtenteMappa;
import com.spring.utenti.dto.NomeCognomeDTO;
import com.spring.utenti.dto.UtenteDTO;
import com.spring.utenti.entity.Utente;
import com.spring.utenti.mapper.Mapper;
// dichiaro la classe dei service 
public class UtenteService {
	private DAOUtenteMappa dao = new DAOUtenteMappa(); 
	
	
	public boolean registra (UtenteDTO dto) {
		// trasforma DTO in entity 
		
		Utente utente =  Mapper.daUtenteDTOAUtente(dto); 
		// e poi chiama il dao
		return dao.insert(utente); 
		
	}
	
	public UtenteDTO cercaPerId(int id) {
		// prima chiama il dao
		Utente utente = dao.selectById(id); 
		if(utente!=null) {
			// trasfomra da entity a dto
			return Mapper.daUtenteAUtenteDTO(utente); 
		}else {
			return null; 
		}
	}
	
	public List<UtenteDTO> selectAll(){
		List<Utente> listaUtenti = dao.selectAll(); 
		List<UtenteDTO> listaUtentiDTO = listaUtenti.stream()
				.map(t ->Mapper.daUtenteAUtenteDTO(t))
				.collect(Collectors.toList());
		
		
		return listaUtentiDTO; 
				
	}
	
	
	public UtenteDTO deleteById(int id) {
		Utente ut=  dao.delete(id); 
		if(ut==null) {
			return null; 
		}
		UtenteDTO dto = Mapper.daUtenteAUtenteDTO(ut);
		return dto; 
	}
	
	// metodo che aggiorna l'email dell'utente
	// prende come parametri un int id, e l'email da aggiornare
	public UtenteDTO updateEmail(int id, String email) {
		// invoco il metodo selectById dell oggetto dao; 
		// seleziono l'utente passando l'id come argomento del metodo invocato dell'oggetto dao 
		// salvo questa selezione in una refenrce di tipo utente
		Utente ut = dao.selectById(id); 
		if(ut==null) {
			return null; 
		}
		
		
		// aggiorno l'email richiamado il setter di utente e gli passo il parametro email come argomento
		ut.setMail(email);
		// restituisco l'oggetto utente aggiornato
		UtenteDTO dto = Mapper.daUtenteAUtenteDTO(ut);
		return dto; 
	}
	
	
	// metodo per tornare una lista di nomi e cognomi degli utenti
	// siccome non volgiamo inviare un oggetto Utente con i soli campi nome e cognome popolati
	// creiamo un ulteriore DTO con i soli campi nome e cognome
	public List<NomeCognomeDTO> getNomiCognomi(){
		// con l'oggetto dao invoco il metodo selectAll(); che restituisce i valori delle coppie chiave-valore
		// salvo questa chiamata in una variabile per riusibilita
		 List<Utente> lista = dao.selectAll(); 
		 // Restituisco uno stream
		 return lista.stream()
			 // trasformo gli oggetti utente
			 // istanzio un oggetto di NomeCognomeDTO; e popolo i campi nome e cognome richiamando i getter della classe
		 	.map(t -> new NomeCognomeDTO(t.getNome(), t.getCognome()))
		 	// salvo i dati in una lista 
		 	.collect(Collectors.toList()); 
	}
	
	
	// 1. Visualizza tutti gli utenti ordinati per nome 
	public List<UtenteDTO> ordinaUtenti() {
		// salvo l'invocazione del metodo selectAll() in una Collection List di Utenti
		List<Utente> lsut = dao.selectAll(); 
		
		// ordini gli oggetti di Utente in ordine alfabetico 
		List<UtenteDTO> listaUtentiOrdinata = lsut.stream()
				.map(t -> Mapper.daUtenteAUtenteDTO(t) )
				.sorted((o1, o2) ->o1.getNome().compareTo(o2.getNome()) )
				.collect(Collectors.toList());
		// restituisco la lista 
		return listaUtentiOrdinata; 
		
	}
	
	
	// 2. visualizza la lisra dei nomi degli studenti 
	public List<String> listaUtenti(){
		List<Utente> listaUtenti =  dao.selectAll(); 
		List<String> listaStringhe = listaUtenti.stream()
				.map(s->s.getNome())
				.collect(Collectors.toList()); 
		return listaStringhe; 
		
		
	}
	
	// 3. Visualizza tutte le mail di "gmail.com"
	

	
	
	
	
}
