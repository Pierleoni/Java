package com.spring.universita.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.universita.dto.CognomeAnnoIscrizioneDTO;
import com.spring.universita.dto.CognomeAnnoNascitaStudenteDTO;
import com.spring.universita.dto.StudenteDTO;
import com.spring.universita.service.StudenteService;

// questa classe è il controller; comunica solo con la service di Studente

@RestController // questa annotation indica a spring che questa classe è un controller
// Spring istanziera questa classe allo start-up della applicazione senza che io debba richiamare il costruttore della classe 
@RequestMapping(path="/home") // questa annotazione definisce il path base della controller
public class StudenteController {
	StudenteService s = new StudenteService(); 
	
	// questa annotazione definisce la mappattura del path per accedere al metodo e il verbo da usare(in questo caso il POST)
	// il secondo parametro dell'annotazione indica il formato dei dati attesi in input
	// essendo una post "consuma" un JSON
	// ovverro è il client a mandare dati strutturati nel body della richiesta al server
	@PostMapping(path="/registra", consumes = "application/json")
	// dichiaro il metodo registra(nome ad alto livello rispetto ad inserisciStudente dicihiarato nella Service) 
	//prende come parametro un oggetto di StudenteDTO
	// l'annotazione accanto al parametro indica che il metodo si aspetta on oggetto JSON nel body della richiesta
	public boolean registra(@RequestBody StudenteDTO dto) {
		// tramite oggetto s:StudenteService invoco il metodo per inserire un nuovo studente e gli passo come argomento l'ggetto DTO in ingresso
		// E restituisco il risultato della chiamata
		return s.inserisciStudente(dto); 
	}
	
	// questa annotazione mappa il metodo come una GET 
	// il path è definito come cerca e il parametro viene passata nel path
	// in sostanza per cercare uno studente bisogna andare su "/cerca" e subito dopo inserire il path variable
	// essendo questa una GET non "consuma" ma "produce" un JSON; 
	// quindi è il server a rispondere con dati strutturati non è il client a mandarglieli
	@GetMapping(path="/cerca/{matricola}", produces = "application/json")
	// dichiato metodo cerca(nome ad alto livello rispetto a cercaStudentePerMatricola dichiarato nella service)
	// Accetta come parametro in ingresso la Stringa Matricola
	// L'annotazione @PathVariable fa in modo che Spring estrae automaticamente il valore dell'URL e lo passa al metodo come parametro
	public StudenteDTO cerca(@PathVariable String matricola) {
		// trmaite oggetto s:StudenteService invoco il metodo cercaStudentePerMatricola e gli passo il parametro in input come argomento della chiamata
		// questo metodo restituisce l'oggetto di StudenteDTO che ha come chiave della mappa quel numero di matricola
		// restituisco il risultato della invocazione
		return s.cercaStudentePerMatricola(matricola); 
	}
	
	@GetMapping(path="/studenti", produces = "application/json")
	public List<StudenteDTO> elencoStudenti(){
		return s.selezionaStudenti();
	}
	
	@DeleteMapping(path="/cancella/{matricola}", produces = "application/json")
	public StudenteDTO delete(@PathVariable  String matricola) {
		return s.deleteByMatricola(matricola); 
	}
	
	
	// Tramite annotation dico che il mapping del metodo sarà una PATCH(aggiornamento parziale della risorsa)
	// definisco il path 
	// in questo caso uso produces perché sto passando una Stringa come parametro e non un oggetto completo di una classe
	// quindi il server risponde con dati strutturati
	// mentre il client invia solo due Stringhe al server, non oggetti di una classe
	
	@PatchMapping(path="/aggiornaIndirizzo/{matricola}", produces = "application/json")
	public StudenteDTO update(@PathVariable String matricola, String newIndirizzo) {
		return s.updateIndirizzo(matricola, newIndirizzo); 
	}
	
	@GetMapping(path="/nomi", produces="application/json")
	public List<String> selectByName(){
		return s.selectNomiStudenti(); 
	}
	
	@GetMapping(path="/cognomeAnnoNascita", produces = "application/json")
	public CognomeAnnoNascitaStudenteDTO selectByCognomeAndAnnoNascita() {
		return s.selectCognomeAnnoNascita(); 
	}
	
	
	@GetMapping(path ="/cognomeAnnoIscrizione", produces = "application/json")
	public CognomeAnnoIscrizioneDTO selectByCognomeAndAnnoIscrizione() {
		return s.iscrittoDaPiuTemp();
	}
	
	
	
}
