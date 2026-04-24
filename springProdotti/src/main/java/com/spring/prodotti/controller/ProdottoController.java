package com.spring.prodotti.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.prodotti.dto.ErrorDTO;
import com.spring.prodotti.dto.ProdottoDTO;
import com.spring.prodotti.service.ProdottoService;

@RestController
@RequestMapping(path="/prodotti")
public class ProdottoController {
	@Autowired
	private ProdottoService service; 
	
	@PostMapping(path="/carica", consumes="application/json")
	public void carica(@RequestBody  ProdottoDTO dto) {
		service.carica(dto);
	}
	
	@GetMapping(path="/cercaId/{id}", produces ="application/json")
	public ProdottoDTO cercaPerId(@PathVariable int id) {
		return service.cercaPerId(id); 
	}
	
	
	
	// -------------------- Gestione degli errori ------------------------------
	// moralmente è come se fosse un catch
	// difatti prende come parametro il tipo di errore che vuoi catturare
	@ExceptionHandler
	public ResponseEntity<ErrorDTO> gestoreErrore(RuntimeException re){
		ErrorDTO dto = new ErrorDTO(re.getMessage());
		return new ResponseEntity<ErrorDTO>(dto, HttpStatus.INTERNAL_SERVER_ERROR); 
	}
}
