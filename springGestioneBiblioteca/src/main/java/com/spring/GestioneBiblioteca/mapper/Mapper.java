package com.spring.GestioneBiblioteca.mapper;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.spring.GestioneBiblioteca.dto.BibliotecaDTO;
import com.spring.GestioneBiblioteca.dto.LibroDTO;
import com.spring.GestioneBiblioteca.dto.LibroNoIsbnDTO;
import com.spring.GestioneBiblioteca.dto.ReportDTO;
import com.spring.GestioneBiblioteca.entity.Biblioteca;
import com.spring.GestioneBiblioteca.entity.Libro;
// Classe che converte Entity -> DTO e DTO ->Entity
// Inoltre ha un metodo che istanzia e restituisce un ReportDTO
public class Mapper {
	// Metodo statico che converte DTO ->Entity  
	// Accetta come parametro un dto:LibroDTO 
	public static Libro DaLibroDTOaLibro(LibroDTO dto) {
		// Istanzia un ogggetto Libro 
		// E inizializza i suoi attributi tramite oggetto in input che invoca i getters 
		return new Libro(dto.getTitolo(), dto.getAutore(), dto.getGenere(), dto.getIsbn(), dto.getNumCopieDisponibili(), dto.getPrezzo(), dto.getAnnoPubblicazione()); 
	}
	
	// metodo statico che converte Entity ->DTO 
	// Accetta come parametro un oggetto l:Libro
	public static LibroDTO DaLibroALibroDTO(Libro l) {
		// Istanzia 
		return new LibroDTO(l.getTitolo(), l.getAutore(), l.getGenere(), l.getIsbn(), l.getNumCopieDisponibili(), l.getPrezzo(), l.getAnnoPubblicazione()); 
	}
	
	public static LibroNoIsbnDTO toLibroNoIsbnDTO(Libro l) {
		return new LibroNoIsbnDTO(l.getTitolo(), l.getAutore(), l.getGenere(), l.getIsbn(), l.getNumCopieDisponibili(), l.getPrezzo(), l.getAnnoPubblicazione());
	}
	
	public static BibliotecaDTO DaBibliotecaABibliotecaDTO(Biblioteca b) {
		return new BibliotecaDTO(b.getNome(), b.getCitta(), b.getAnnoFondazione()); 
	}
	
	public static Biblioteca DaBibliotecaDTOABiblioteca(BibliotecaDTO dto) {
		return new Biblioteca(dto.getNome(), dto.getCitta(), dto.getAnnoFondazione()); 
	}

	
	public static ReportDTO generaReportDaLibri(Collection<Libro> libri) {
		
		List<String> etichettaLibri = libri.stream()
				.map(l->l.getTitolo() + " - " + l.getAutore() + " (" + l.getAnnoPubblicazione() + ")")
				.collect(Collectors.toList()); 
		
		int totaleCopieDisponibili = libri.stream()
				.mapToInt(l->l.getNumCopieDisponibili())
				.sum(); 
		
		long numeroLibriNonDisponibili = libri.stream()
				.filter(p->p.getNumCopieDisponibili()==0)
				.count(); 
		
		double mediaPrezzi = libri.stream()
				.collect(Collectors.averagingDouble(l->l.getPrezzo())); 
		
		// TODO: continuare da qui
		List<String> autoriNonDisponibili = libri.stream()
				.filter(l->l.getNumCopieDisponibili()==0)
				.map(l->l.getAutore())
				.collect(Collectors.toList()); 
		
		
		Map<String, List<String>> libriPerGenere = libri.stream()
				.collect(Collectors.groupingBy(l->l.getGenere(), Collectors.mapping(l->l.getIsbn(), Collectors.toList()))); 
		return new ReportDTO(etichettaLibri, autoriNonDisponibili, totaleCopieDisponibili, numeroLibriNonDisponibili, mediaPrezzi, libriPerGenere);   
	}
	
	
}
