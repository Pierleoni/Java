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

import com.spring.universita.dto.ProfessoreDTO;
import com.spring.universita.service.ProfessoreService;
@RestController
@RequestMapping(path="/professori")
public class ProfessoreController {
	ProfessoreService service = new ProfessoreService(); 
	@PostMapping(path="/registra", consumes="application/json")
	public boolean registra(@RequestBody ProfessoreDTO dto) {
		return service.insert(dto); 
	}
	
	@GetMapping(path="/cerca/{id}", produces="application/json")
	public ProfessoreDTO cerca(@PathVariable  int id) {
		return service.cercaProfPerId(id); 
	}
	
	
	@GetMapping(path="/listaProfessori", produces="application/json")
	public List<ProfessoreDTO> selectAll(){
		return service.selezionaProfessori(); 
	}
	
	@DeleteMapping(path="/cancella/{id}", produces="application/json")
	public ProfessoreDTO delete(int id) {
		return service.cancellaProf(id); 
	}
	
	@PatchMapping(path="/aggiorna/{id}", produces="application/json")
	public ProfessoreDTO aggiornaMateria(@PathVariable  int id, String newMateria) {
		return service.updateMateria(id, newMateria); 
	}
	
	@GetMapping(path="/professoriMateria/{materia}", produces="application/json")
	public List<ProfessoreDTO> elencoProfPerMateria(@PathVariable String materia){
		return service.listaProfMateriaSpecifica(materia); 
	}
	
	@GetMapping(path="/profPerCognome", produces="application/json")
	public List<ProfessoreDTO> listaProfPerCognome(){
		return service.listaProfPerCognome(); 
	}
	
	@GetMapping(path ="/materie", produces = "application/json")
	public List<String> listaMaterie(){
		return service.ListaMaterieInsegnate(); 
	}

}
