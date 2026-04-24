package com.spring.rubricaTelefonica.mapper;

import java.util.List;

import java.util.stream.Collectors;

import com.spring.rubricaTelefonica.dto.ContattoTelefonicoDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioAnnoCreazioneDTO;

import com.spring.rubricaTelefonica.dto.RubricaDTO;
import com.spring.rubricaTelefonica.entity.ContattoTelefonico;
import com.spring.rubricaTelefonica.entity.Rubrica;
// classe che converte gli oggetti della entity  della Rubrica in oggetti DTO della RubricaDTO
public class Mapper {
	
	public static ContattoTelefonicoDTO daContattoAContattoDTO(ContattoTelefonico c) {
		return new ContattoTelefonicoDTO(c.getId(), c.getNome(), c.getCognome(), c.getNumTelefono(), c.getDataNascita());
	}
	
	
	public static ContattoTelefonico daContattoDTOAContattoTelefonico(ContattoTelefonicoDTO ctDTO) {
		return new ContattoTelefonico(ctDTO.getId(), ctDTO.getNome(), ctDTO.getCognome(), ctDTO.getNumTelefono(), ctDTO.getDataNascita()); 
	}
	
	// metodo statico che restituisce un oggetto entity della Rubrica
	// accetta come parametro un oggetto dto:RubricaDTO
	public static Rubrica daRubricaDTOARubrica(RubricaDTO dto) {
		// siccome la entity ha un attributo List<ContattoTelefonico> devo restituire al client l'oggetto completo di Rubrica
		// Ma siccome in input ho un oggetto DTO e devo convertirlo in oggetto Rubrica 
		// Dichiaro una reference di List che contiene oggetti COntattoTelefonico
		List<ContattoTelefonico> contatti = 
				// tramite oggetto in input invoco il getter che restituisce la listaDTO 
				//e avvio uno stream dati a partire da questa lista
				dto.getContattiDTO().stream()
				// Per ogni oggetto di ContattoTelefonicoDTO presente nella lista lo converto in oggetto di ContattoTelefonico
				.map(ctDTO->daContattoDTOAContattoTelefonico(ctDTO))
				// salvo tutti gli oggetti convertiti in una nuova lista
				.collect(Collectors.toList()); 
		// Istanzio un oggetto  r:Rubrica 
		// a partire dall'oggetto dto in input che invoca i getters della RubricaDTO
		 Rubrica r = new Rubrica(dto.getId(), dto.getNomeProprietario(), dto.getAnnoCreazione(), contatti); 
//		 Restituisco l'oggetto
		 return r; 
	}

	// metodo statico che restituisce oggetti dto:RubricaDTO 
	// accetta in input un oggetto  della entity r:Rubrica 
	public static RubricaDTO daRubricaARubricaDTO(Rubrica r) {
		// Siccome adesso RubricaDTO ha una lista di oggetti ContattoTelefonicoDTO devo restituire anche questo campo al client
		
		List<ContattoTelefonicoDTO> contattiDTO = 
				// siccome ho un oggetto r:Rubrica in input ma devo tornare un oggetto DTO completo
				// acceddo alla lista di ContattoTelefonico nella entity r.Rubrica
				// avvio uno stream a partire da questa lista
				r.getContatti().stream()
				// Per ogni oggetto c:ContattoTelefonico, lo converto in un oggetto di ContattoTelefonicoDTO
				.map(c->daContattoAContattoDTO(c))
				.collect(Collectors.toList()); 
		// restituisce un oggetto dto, inizializzando i campi a partire dal parametro in input
		// che invoca i getters della entity
		// escluso l'ultimo parametro
		return new RubricaDTO(r.getId(), r.getNomeProprietario(), r.getAnnoCreazione(), contattiDTO); 
	}
	
	// metodo statico che restituisce un oggetto di ProprietarioAnnoCreazioneDTO; 
	// serve per far visualizzare solo il proprietario e l'anno di creazione della rubrica
	// evita che il campo id venga inviato al client come null
	// accetta come parametro di input un oggetto della entity r:Rubrica
	public static ProprietarioAnnoCreazioneDTO daRubricaAProprietarioAnnoCreazioneDTO(Rubrica r) {
		// restituisce un oggetto di ProprietarioAnnoCreazioneDTO inizializzando i campi 
		// a partire dal parametro di input che richiama i getters della entity 
		return new ProprietarioAnnoCreazioneDTO(r.getNomeProprietario(), r.getAnnoCreazione()); 
	}
	
	
	
	
}
