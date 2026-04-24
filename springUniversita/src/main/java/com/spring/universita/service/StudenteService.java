package com.spring.universita.service;

import java.util.Comparator;
import java.util.List;


import java.util.stream.Collectors;

import com.spring.universita.dao.DAOStudenteMappa;
import com.spring.universita.dto.CognomeAnnoIscrizioneDTO;
import com.spring.universita.dto.CognomeAnnoNascitaStudenteDTO;
import com.spring.universita.dto.StudenteDTO;
import com.spring.universita.entity.Studente;
import com.spring.universita.mapper.Mapper;

public class StudenteService {
	// siccome la Service nella Struttura comunica con il dao istanzio un oggetto dao di DAOStudenteMappa
	private DAOStudenteMappa dao= new DAOStudenteMappa(); 
	
	
	// 
	public boolean inserisciStudente(StudenteDTO dto) {
		Studente s = Mapper.daStudenteDTOAStudente(dto); 
		return dao.inserisci(s); 
	}
	
	
	public StudenteDTO cercaStudentePerMatricola(String matricola) {
		Studente s = dao.cercaPerMatricola(matricola); 
		if(s==null) {
			return null; 
			
		}
		StudenteDTO dto = Mapper.daStudenteAStudenteDto(s); 
		return dto; 
		
	}
	
	
	public List<StudenteDTO> selezionaStudenti(){
		List<Studente> listaStudenti = dao.selectAll(); 
		List<StudenteDTO> listaStudentiDTO = listaStudenti.stream()
				.map(s->Mapper.daStudenteAStudenteDto(s))
				.collect(Collectors.toList()); 
		return listaStudentiDTO; 
	}
	
	
	public StudenteDTO deleteByMatricola(String matricola) {
		Studente s = dao.deleteByMatricola(matricola); 
		if(s==null) {
			return null;
		}
		
		StudenteDTO dto = Mapper.daStudenteAStudenteDto(s); 
		return dto; 
		
	}
	
	// metodo per aggiornare l'indirizzo dello studente
	// accetta in input la matricola e il nuovo indirizzo
	
	public StudenteDTO updateIndirizzo(String matricola, String nuovoIndirizzo) {
		
		// tramite l'oggetto dao invoco il metodo cercaPerMatricola definito nel dao
		// passo come parametro l'input matricola
		// salvo questa chiamata in una reference di Studente
		Studente s = dao.cercaPerMatricola(matricola); 
		// Se la reference è null 
		if(s==null) {
			// ritorno null
			return null; 
		}
		// altrimenti tramite il setter in studente setto il nuovo indirizzo
		s.setIndirizzo(nuovoIndirizzo);
		// Invoco il metodo statico definito in Mapper e gli passo come parametro la reference di Studente
		// questo metodo statico converte gli oggetti Studente in oggetti StudenteDTO
		// Salvo questa chiamata in una reference di StudenteDTO
		StudenteDTO dto = Mapper.daStudenteAStudenteDto(s); 
		// restituisco la reference
		return dto; 
	}
	
	// metodo che restituisce una lista dei nomi degli studenti
	public List<String> selectNomiStudenti(){
		// Dichiaro una lista di studenti in cui salvo la chiamata alla funzione selectAll del DAO
		List<Studente> listaStudenti = dao.selectAll(); 
		// Dichiaro una lista di stringhe 
		List<String> listaNomiStudenti = 
				// Avvio lo stream dei dati partendo dalla lista di studenti
				listaStudenti.stream()
				// Avvio trasformazione; per ogni oggetto s di Studente invoco il metodo della conversione da Studente a StudenteDTO
				// gli passo come argomento l'oggetto s 
				.map(s ->Mapper.daStudenteAStudenteDto(s))
				// uso un secondo map per estrarre solo il nome per ciascun oggetto di StudenteDTO 
				.map(dto->dto.getNome())
				// Salvo questa estrazione nella lista 
				.collect(Collectors.toList()); 
		// restituisco la lista 
		return listaNomiStudenti; 
				
	}
	
	// Dichiaro metodo che restituisce un ogetto di CognomeAnnoNascitaStudenteDTO
	// non prende parametri in ingresso
	public CognomeAnnoNascitaStudenteDTO selectCognomeAnnoNascita(){
		// tramite l'oggetto dao invoco il metodo selectAll implementato nel dao
		// lo faccio referenziare da una reference di List che contiene oggetti dell'Entity Studente
		List<Studente> studenti = dao.selectAll(); 
		
		// Dichiaro reference del DTO CognomeAnnoNascitaStudenteDTO in cui salvo uno stream dei dati a partire dalla lista studenti
		CognomeAnnoNascitaStudenteDTO  studentePiuGiovane= studenti.stream() // avvio la connessione
				// Trasformo ogni oggetto di Studente in oggetti di StudenteDTO
				.map(t ->Mapper.daStudenteAStudenteDto(t) )
				// Per ogni oggetto di StudenteDTO appena trasformato istanzio un nuovo oggetto di CognomeAnnoNascitaStudenteDTO
				// E per ogni oggetti di StudenteDTO accedo al cognome e all'anno di nascita
				.map(dto -> new CognomeAnnoNascitaStudenteDTO(dto.getCognome(), dto.getAnnoNascita()))
				
				// Restituisce l'elemento con l'anno di nascita più alto (studente più giovane),
				// confrontando gli interi dell'anno di nascita di ogni CognomeAnnoNascitaStudenteDTO
				.max(Comparator.comparingInt(dto->dto.getAnnoNascita()))
				// altrimenti restituisce null se la lista è vuota
				.orElse(null);
		
		// restituisco l'oggetto 
		return studentePiuGiovane; 
	}
	
	// dichiaro metodo che mi restituisce il cognome e l'anno di iscrizione dello studente iscritto da più tempo
	// non prende parametri in ingresso
	public CognomeAnnoIscrizioneDTO iscrittoDaPiuTemp() {
		// tramite oggetto dao invoco la funzione selectAll() e salvo l'esecuzione della chiamata in una reference di List
		List<Studente> studenti = dao.selectAll(); 
		// Uso una reference di CognomeAnnoIscrizioneDTO in cui salvo uno stream dati a partire dalla lista studenti
		CognomeAnnoIscrizioneDTO studIscrittoDaPiuTempo = studenti.stream() // avvio lo stream
				// Per ogni oggetto di Studente contenuto nella lista lo trasformo in un oggetto di StudenteDTO
				.map(s ->Mapper.daStudenteAStudenteDto(s))
				
				
				// per ogni oggetto dto appena trasformato istanzio un oggetto di CognomeAnnoIscrizioneDTO
				// inizializzo i campi dell'oggetto tramite l'oggetto dto e i getter della classe 
				// nota: benché nella classe CognomeAnnoIscrizioneDTO ho il getter getAnnoIscrizione, qui mi fa usare
				// il getter getAnnoImm() della classe StudenteDTO; questa discrepanza è solo un fatto di naming
				// non va ad inefficciare in alcun modo l'esecuizione e la logica applicativa
				//Il valore viene semplicemente trasferito da un campo all'altro tramite il costruttore
				.map(dto->new CognomeAnnoIscrizioneDTO(dto.getCognome(), dto.getAnnoImm()))
			
				// restituisco l'elemento con l'anno di iscrizione più basso(studente iscritto da più tempo)
				.min(Comparator.comparingInt(dto->dto.getAnnoIscrizione()))
				// altrimenti restituisce null se la lista è vuota
				.orElse(null); 
		
		// restituisco l'oggetto
		return studIscrittoDaPiuTempo; 
				
	}
	


}
