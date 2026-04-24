package com.spring.universita.service;

import java.util.List;
import java.util.stream.Collectors;

import com.spring.universita.dao.DAOProfessoreMappa;
import com.spring.universita.dto.ProfessoreDTO;
import com.spring.universita.entity.Professore;
import com.spring.universita.mapper.MapperProfessore;
// questa classe essendo la service comunica solo con oggetti DAO
// si pone in mezzo al Controller e al DAO
// converte gli oggetti Entity in DTO prima di passarli alla Controller
// E converte gli oggetti DTO in Entity prima di passarli al DAO
public class ProfessoreService {
	// Istnazio un oggetto dao 
	DAOProfessoreMappa dao = new DAOProfessoreMappa(); 
	
	// Metodo per inserire un nuovo Professore 
	// Prende come parametro in ingresso un oggetto di ProfessoreDTO
	public boolean insert(ProfessoreDTO dto) {
		// Trmaite metodo statico del mapper relativo converto il parametro della funzione in un oggetto della Entity
		// Salvo questa operazione in una reference della Entity Professore
		Professore p = MapperProfessore.daProfessoreDTOAProfessore(dto); 
		// retituisco il risultato del metodo inserisci del dao passando come parametro la reference p:Professore
		return dao.inserisci(p); 
		
	}
	
	
	// Metodo per cercare un ProfessoreDTO a partire dal suo id 
	// accetta come parametro un intero che rappresenta l'id del ProfessoreDTO
	public ProfessoreDTO cercaProfPerId(int id) {
		// tramite l'oggetto dao invoco il metodo cercaPerId e gli passo come argomento il parametro in ingresso
		// faccio referenziare questa operazione di ricerca tramite una reference di Professore
		Professore prof = dao.cercaPerId(id);
		// se la reference punta a null
		if(prof==null) {
			// restituisco null
			return null; 
		}
		
		// Altrimenti, tramite metodo statico del Mapper converto l'oggetto di Professore in un oggetto di ProfessoreDTO
		// Faccio referenziare questa operazione tramite una reference di ProfessoreDTO
		ProfessoreDTO dto = MapperProfessore.daProfessoreAProfessoreDTO(prof);
		// Restituisco l'oggetto dto
		return dto; 
	}
	
	// metodo che restituisce una lista di ProfessoreDTO
	// In altre parole restituisce tutti gli elementi presenti nella lista
	public List<ProfessoreDTO> selezionaProfessori(){
		// Tramite oggetto dao invoco il metodo selectAll
		// Faccio refenrziare la chiamata all'operazione tramite una reference di List<Professore>
		// In altre parole salvo questa operazione in una lista che contiene oggetti dell'Entity Professore
		List<Professore> professori = dao.selectAll(); // questo metodo arrivando dal dao mi restituisce una Lista di p:Professore
		
		// A partire dalla lista professori avvio uno stream dati
		List<ProfessoreDTO> listDto = professori.stream() // avvio lo stream dei dati
				// Per ogni oggetto p:Professore contenuto nella lista originale
				// Trasformo ognuno di questi oggetti in oggetti dto:ProfessoreDTO
				.map(p ->MapperProfessore.daProfessoreAProfessoreDTO(p))
				// Impacchetto questa trasformazione in una lista
				.collect(Collectors.toList());
		// restitusico la listaDto che contiene adesso oggetti dto:ProfessoreDTO
		return listDto; 
	}
	
	// metodo per cancellare un professoreDTO a partire dal suo id
	public ProfessoreDTO cancellaProf(int id) {
		// Tramite oggetto dao invoco il metodo cancellaIlProf, passandogli come argomento il parametro id in ingresso alla funzione
		// refenrezio questa invocazione tramite un oggetto p:Professore; questo perché il DAO comunica solo con oggetti della Entity
		Professore p = dao.cancellaIlProf(id); // questo metodo restituisce l'oggetto p:Professore appena cancellato
		// se la reference p punta a null
		if(p == null) {
			// Restituisco null
			return null; 
		}
		// Altrimenti converto l'oggetto p in oggetto dto:ProfessoreDTO
		
		ProfessoreDTO dto = MapperProfessore.daProfessoreAProfessoreDTO(p); 
		// restituisco l'oggetto 
		return dto; 
	}
	
	
	// Metodo che restiruisce un oggetto di ProfessoreDTO con la materia aggiornata
	// Accetta come parametri l'id e la nuova materia insegnata
	public ProfessoreDTO updateMateria(int id, String newMateria) {
		// tramite oggetto dao invoco il metodo cercaPerId e gli passo come argomento l'id in ingresso
		// referenzio questa invocazione tramite reference di p:Professore 
		Professore p = dao.cercaPerId(id);
		// se la reference punta a null
		if(p == null) {
			// restituisco null
			return null;
		}
		// tramite oggetto p invoco il setter della materia e gli passo come argomento la nuova materia
		p.setMateria(newMateria);
		// converto l'oggetto p in oggetto dto:ProfessoreDTO
		ProfessoreDTO dto = MapperProfessore.daProfessoreAProfessoreDTO(p);
		// restituisco l'oggetto dto
		return dto; 
	}
	// metodo che restituisce una lista di oggetti dto:ProfessoreDTO
	// accetta in ingresso una Stringa che rappresenta la materia
	public List<ProfessoreDTO> listaProfMateriaSpecifica(String materia){
		// tramite oggetto dao invoco il metodo per selezionare tutti i professori
		// salvo questa invocazione in una refenerce di List che contiene oggetti Professore
		List<Professore> professori = dao.selectAll(); 
		// avvio lo stream dati a partire dalla lista professori
		List<ProfessoreDTO> listDto = professori.stream()
				// per ogni oggetto p:Professore tramite metodo statico del Mapper lo converto in un oggetto ProfessoreDTO
				.map(p ->MapperProfessore.daProfessoreAProfessoreDTO(p))
				// filtro ogni oggetto oggetto dto:ProfessoreDTO ritornado la materia
				// se la materia insegnata è uguale alla Stringa in ingresso la restituisco
				.filter(dto -> dto.getMateria().equals(materia))
				// Salvo i risultati in una lista
				.collect(Collectors.toList()); 
		// Restituico la lista
		return listDto; 
	}
	
	
	public List<ProfessoreDTO> listaProfPerCognome(){
		List<Professore> professori = dao.selectAll(); 
		List<ProfessoreDTO> listProfessoriOrdinatiPerCognome = professori.stream()
				.map(p ->MapperProfessore.daProfessoreAProfessoreDTO(p))
				.sorted((dto1, dto2) ->dto1.getCognome().compareTo(dto2.getCognome()))
				.collect(Collectors.toList()); 
		return listProfessoriOrdinatiPerCognome; 
	}
	
	
	public List<String> ListaMaterieInsegnate(){
		List<Professore> professori = dao.selectAll(); 
		List<String> listaMaterie = professori.stream()
				.map(p ->MapperProfessore.daProfessoreAProfessoreDTO(p))
				.map(dto->dto.getMateria())
				.collect(Collectors.toList()); 
		return listaMaterie; 
	}

}
