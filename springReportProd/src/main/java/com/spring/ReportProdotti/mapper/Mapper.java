package com.spring.ReportProdotti.mapper;


import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.spring.ReportProdotti.dto.ProdottoDTO;
import com.spring.ReportProdotti.dto.ProdottoNoIdDTO;
import com.spring.ReportProdotti.dto.ReportDTO;
import com.spring.ReportProdotti.entity.Prodotto;

// Classe dedita solo alla conversione da entity a DTO e viceversa

public class Mapper {
	
	// metodo statico che restituisce un oggetto di ProdottoDTO 
	// accetta come parametro di input un oggetto p:Prodotto
	public static ProdottoDTO daProdottoAProdottoDTO(Prodotto p) {
		// Restituisce un oggetto di ProdottoDTO i cui attributi vengono inizializzati tramite oggetto p che invoca i getters
		return new ProdottoDTO(p.getId(), p.getMarca(), p.getModello(), p.getDescrizione(), p.getCategoria(), p.getPrezzoConsigliato(), p.getPrezzoMassimo(), p.getQuantità()); 
		
	}
	
	
	public static Prodotto daProdottoDTOAProdotto(ProdottoDTO dto) {
		return new Prodotto(dto.getId(), dto.getMarca(), dto.getModello(), dto.getDescrizione(), dto.getCategoria(), dto.getPrezzoConsigliato(), dto.getPrezzoMassimo(), dto.getQuantità()); 
	}
	
	
	public static ProdottoNoIdDTO daProdottoAProdottoNoId(Prodotto p) {
		return new ProdottoNoIdDTO(p.getMarca(), p.getModello(), p.getDescrizione(), p.getCategoria(), p.getPrezzoConsigliato(), p.getPrezzoMassimo(), p.getQuantità()); 
	}
	
	
	// Metodo che Restituisce un oggetto ReportDTO 
	// Accetta come parametro di input una Collection di prodotti
	public static ReportDTO generaReportDaProdotti(Collection<Prodotto> prodotti) {
		// 1. Restituire l'elenco delle descrizione dei prodotti
		// A partire dalla collection in input avvio uno stream 
		// Salvo questo stream in un oggetto di List contenente delle stringhe
		List<String> elencoDescrizioneProdotti = prodotti.stream()
				// Per ogni oggetto p:Prodotto, nella collection, estraggo la descrizione
				.map(p->p.getDescrizione())
				// Salvo il risultato in una lista 
				.collect(Collectors.toList()); 
		
		
		// 2. Calcolare il numero di pezzi in magazzino sommando le quantità
		// A partire dalla collection avvio uno stream e lo salvo in una variabile di tipo int
		int numPezziImmagazzinati =  prodotti.stream()
				// Estraggo la quantità per ciascun oggetto p:Prodotto
				.mapToInt(p->p.getQuantità())
				// E le sommo 
				.sum(); 
		
		
		// 3. Calcolare il totale dei prodotti non disponibili
		// A partire dalla collection in input avvio uno stream 
		// E lo salvo in una variabile di tipo int 
		int numTotProdottiNonDisp = (int) prodotti.stream()
				// Per ciascun oggetto p:Prodotto, li filtro se la quantità è pari a 0 
				.filter(p->p.getQuantità()==0)
				// E conto gli oggetti p:Prodotto con quantita paria a zero
				.count(); 
		
		// A partire dal parametro di input avvio uno stream, e lo salvo in una variabile di tipo double 
		double mediaPrezzoConsigliato = prodotti.stream()
				// Rrstotuisco la media dei prezzi consigliati per ciascun p:Prodotto
				.collect(Collectors.averagingDouble(p-> p.getPrezzoConsigliato())); 
		
		// A partire dal parametro di input avvio uno stream 
		// Lo referenzio con una Reference di List<String> 
		List<String> elencoModelliProdottiNonDisp = prodotti.stream()
				// Filtro per ciascun p:Prodotto la cui quantità è pari a 0
				.filter( p->p.getQuantità()==0)
				// Estraggo il modello di ciascun prodotto 
				.map( t -> t.getModello())
				// E salvo il risultato in una lista 
				.collect(Collectors.toList()); 
		
		
		// A partire dal parametro di input avvio uno stream 
		// Lo referenzio con una Reference di Map 
		Map<String, List<Integer>> mappa = prodotti.stream()
//				.map(t->t.getCategoria())
//				.map( t -> t.getId())
				// Raggruppo gli elementi per categoria
				// E per ogni categoria estraggo l'id e lo raccolgo in una lista di interi
				.collect(Collectors.groupingBy(p->p.getCategoria(), Collectors.mapping(p->p.getId(), Collectors.toList()))); 
		// Restituisco oggetto di ReportDTO inizializzando i campi con queste variaibili
		return new ReportDTO(elencoDescrizioneProdotti, numPezziImmagazzinati, numTotProdottiNonDisp, mediaPrezzoConsigliato, elencoModelliProdottiNonDisp, mappa); 
		
		
		
				
				
	}
}
