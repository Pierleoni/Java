package com.spring.universita.mapper;

import com.spring.universita.dto.ProfessoreDTO;
import com.spring.universita.entity.Professore;

// questa classe si occupa di convertire gli oggetti di Professore ad oggetti ProfessoreDTO e viceversa
public class MapperProfessore {
	// dichiaro metodo statico che restituisce un oggetto Professore
	// accetta come parametro un oggetto di ProfessoreDTO
	// in altre parole converte gli oggetti di ProfessoreDTO in oggetti di Professore
	public static Professore daProfessoreDTOAProfessore(ProfessoreDTO dto ) {
		// restituisco un istanza della classe professore
		// inzializzo l'istanza richiamando i getter degli attrributi tramite il parametro in ingresso
		return new Professore(dto.getId(), dto.getNome(), dto.getCognome(), dto.getMateria()); 
	}
	
	// dichiaro metodo statico che converte oggetti di Professore in oggetti di ProfessoreDTO
	// accetta come parametro in ingresso un oggetto di Professore
	public static ProfessoreDTO daProfessoreAProfessoreDTO(Professore p) {
		// restituisco un istanza di ProfessoreDTO e inizializzo l'istanza invocando i getter tramite l'oggetto di Professore in input al metodo
		return new ProfessoreDTO(p.getId(), p.getNome(), p.getCognome(), p.getMateria()); 
	}

}
