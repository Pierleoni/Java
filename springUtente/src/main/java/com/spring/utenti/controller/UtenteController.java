package com.spring.utenti.controller;

import java.util.List;



import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.utenti.dto.NomeCognomeDTO;
import com.spring.utenti.dto.UtenteDTO;
//import com.spring.utenti.entity.Utente;
import com.spring.utenti.service.UtenteService;

@RestController
@RequestMapping(path="/utenti")
public class UtenteController {

    
	private UtenteService service = new UtenteService(); 
    
	
	@PostMapping(path="/registra", consumes = "application/json")
	public boolean registra(@RequestBody  UtenteDTO utente) {
		// fake : fingiamo di registare questo utente
//		System.out.println("Ho registrato questo utente: " + utente.getNome());
//		return true; 
		return service.registra(utente); 
		
	}

	@GetMapping(path="/elenco",produces = "application/json")
	public List<UtenteDTO> elencoUtenti(){
		return service.selectAll(); 
	}
	
	
	@DeleteMapping(path="/elimina/{id}", produces = "application/json")
	public UtenteDTO delete(@PathVariable int id) {
		return service.deleteById(id); 
	}
	
	
	@PatchMapping(path="/aggiorna/{idUtente}", produces="application/json")
	public UtenteDTO updateE(@PathVariable int idUtente, String email) {
		return service.updateEmail(idUtente, email); 
	}
	
	@GetMapping(path="/cerca/{idUtente}", produces = "application/json")
	public UtenteDTO cerca(@PathVariable  int idUtente) {
		// un altra versione fake
		
//		return new Utente(idUtente, "Mario", "Rossi", "example@gmail.com", "333456786"); 
		return service.cercaPerId(idUtente); 
		
	}
	
	@GetMapping(path="/nomiCognomi", produces="application/json")
	public List<NomeCognomeDTO> getNomiCognomi(){
		return service.getNomiCognomi(); 
	}

}
