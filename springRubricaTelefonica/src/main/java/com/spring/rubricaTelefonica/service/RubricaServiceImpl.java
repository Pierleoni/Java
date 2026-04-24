package com.spring.rubricaTelefonica.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.rubricaTelefonica.dao.DAORubricaTelefonica;
import com.spring.rubricaTelefonica.dto.ContattoTelefonicoDTO;
import com.spring.rubricaTelefonica.dto.NomeCognomeGruppoContattoTelefonicoDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioAnnoCreazioneDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioNumContattiDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioNumTotaleDTO;
import com.spring.rubricaTelefonica.dto.RubricaDTO;
import com.spring.rubricaTelefonica.entity.ContattoTelefonico;
import com.spring.rubricaTelefonica.entity.Rubrica;
import com.spring.rubricaTelefonica.mapper.Mapper;

@Service
public class RubricaServiceImpl implements RubricaService {
	
	@Autowired
	private DAORubricaTelefonica dao; 

	@Override
	public void carica(RubricaDTO rDTO) {
		Rubrica r = Mapper.daRubricaDTOARubrica(rDTO);
		dao.insert(r);
		

	}

	@Override
	public RubricaDTO selezionaPerId(int id) {
		Rubrica rub = dao.selectByid(id); 
		return Mapper.daRubricaARubricaDTO(rub); 
	}

	@Override
	public List<RubricaDTO> selectAll() {
		List<Rubrica> listaRubrica = dao.selectAll(); 
		List<RubricaDTO> listaDTO = listaRubrica.stream()
				.map(r->Mapper.daRubricaARubricaDTO(r))
				.collect(Collectors.toList()); 
		return listaDTO; 
	}

	@Override
	public RubricaDTO delete(int id) {
		// tramite oggetto dao invoco il metodo delete e gli passo come argomento il parametro in input
		// E lo faccio referenziare da un oggetto di Rubrica 
		Rubrica rub = dao.delete(id); 
		
		// Se la reference punta a null 
		if (rub==null) {
			// Lancio un NullPointerException
			throw new NullPointerException(); 
		}
		// Altrimenti converto l'oggetto della entity in un oggetto della RubricaDTO 
		// Faccio referenziare questa operazione da un oggetto del DTO 
		RubricaDTO dto = Mapper.daRubricaARubricaDTO(rub); 
		// Restituisco l'oggetto
		return dto; 
	}

	@Override
	public ProprietarioAnnoCreazioneDTO proprietarioAnnoCreazione(int id) {
		// seleziono la rubrica per il suo id 
		// e la faccio referenziare da un oggetto della entity 
		Rubrica rub = dao.selectByid(id); 
		// Tramite il mapper invoco il metodo della conversione da Rubrica a ProprietarioAnnoCreazioneDTO
		// passo come argomento della chiamata l'oggetto rub:Rubrica
		// Questa operazione la faccio referenziare da un oggetto dto:ProprietarioAnnoCreazioneDTO
		ProprietarioAnnoCreazioneDTO dto = Mapper.daRubricaAProprietarioAnnoCreazioneDTO(rub);
		// restituisco l'oggetto 
		return dto; 
	}
	
	
	// metodo della per modificare il nome del proprietario della rubrica a partire dal suo id
	@Override
	// questo metodo accetta come parametri in input l'id della rubrica e la stringa che rappresenta 
	// il nuovo nome del proprietario
	public RubricaDTO modificaNomeProprietario(int id, String nuovoProprietario) {
		// tramite oggetto del dao invoco il metodo per selezionare la rubrica tramite il suo id 
		// gli passo l'id come argomento della chiamata 
		// faccio referenziare questa operazione da un oggetto r:Rubrica
		Rubrica r = dao.selectByid(id); 
		// se la reference punta a null 
		if(r==null) {
			// Lancio un eccezzione
			throw new NullPointerException("Errore! La reference punta a null."); 
			
		}
		// Altrimenti invoco il setter per il nome del proprietario
		// e passo la stringa in input come argomento della chiamata
		r.setNomeProprietario(nuovoProprietario);
		// invoco metodo statico per la conversione da Entity a DTO e gli passo come argomento l'oggetto della Rubrica
		// Faccio refernziare questa conversione da un oggetto dto:RubricaDTO
		RubricaDTO dto = Mapper.daRubricaARubricaDTO(r); 
		// Restituisco l'oggetto
		return dto; 
	}

	// metodo per modificare l'anno di creazione della rubrica
	// Restituisce un oggetto dto:RubricaDTO
	@Override
	// Come parametri di input accetta l'id e il nuovo anno di creazione 
	public RubricaDTO modificaAnnoCreazione(int id, int nuovoAnno) {
		// Tramite oggetto dao invoco il metodo per selezionare la rubrica per l'id
		// passo come argomento della chiamata il parametro id 
		// Referenzio questa chiamata tramite una reference di un oggetto della rubrica
		Rubrica r = dao.selectByid(id); 
		// Se la reference punta a null
		if(r==null) {
			// Lancio una eccezione 
			throw new NullPointerException("Errore! La reference punta a null."); 
		}
		// Altrimenti invoco il setter dell'anno di creazione e passo come argomento il secondo parametro in input
		r.setAnnoCreazione(nuovoAnno);
		// Invoco metodo statico del mapper per convertire l'oggetto della entity in un oggetto dto 
		RubricaDTO dto = Mapper.daRubricaARubricaDTO(r);
		// Restituisco l'oggetto 
		return dto; 
	}
	
	// Metodo che restituisce oggetti di ProprietarioNumTotaleDTO
	
	@Override
	public ProprietarioNumTotaleDTO nomiProprietariNumTotale() {
		// Tramite oggetto dao invoco il metodo selectAll()
		// Faccio referenziare questa operazione da una reference di List<Rubrica>
		List<Rubrica> lista = dao.selectAll(); 
		// A partire da questa lista avvio uno stream dati e la faccio referenziare da una reference List di stringhe
		List<String> listaProprietari = lista.stream()
				// Per ogni oggetto Rubrica nella lista li trasformo accedendo al nome di ciascun proprietario per ogni oggetto Rubrica presente nella lista
				.map(r->r.getNomeProprietario())
				// Salvo queste trasformazioni in una lista 
				.collect(Collectors.toList());
		// Per calcolare il totale del numero di rubriche 
		// invoco metodo size() sulla lista di stringhe e la salvo in una variabile di tipo int
		int totale = listaProprietari.size(); 
		
		// Istanzio un oggetto di ProprietarioNumTotaleDTO
		// Inizializzando gli attributi con la lista di stringhe e la variabile totale
		// Restiuisco questa chiamata al costruttore di ProprietarioNumTotaleDTO
		return new ProprietarioNumTotaleDTO(listaProprietari, totale);
		
		// In questo caso non mi serve un metodo statico di conversione perché non devo convertire un oggetto 
		// della entity in un oggetto DTO 
		// Perché in questo caso sto aggregando dati da un intera lista per costruire un oggetto completamente nuovo che 
		//non corrisponde a nessuna singola riga del database
		// Questa operazione, corrisponde, similarmente a una aggregazione SQL-like: SELECT proprietario, COUNT(*) FROM rubrica
	}

	// metodo che deve restituire il nome del proprietario e l'anno di creazione più vecchio della rubrica 
	@Override
	public ProprietarioAnnoCreazioneDTO annoCreazionePiuVecchio() {
		// tramite oggetto dao invoco il metodo selectAll()
		// Faccio referenziare questa chiamata da una reference List che contiene oggetti Rubrica
		List<Rubrica> lista = dao.selectAll(); 
		// Avvio uno stream dati a partire dalla lista e faccio referenziare questa operazione da una refenrece dto:ProprietarioAnnoCreazioneDTO
		ProprietarioAnnoCreazioneDTO dto = lista.stream()
				// Per ogni oggetto r:Rubrica nella lista lo converto in un oggetto ProprietarioAnnoCreazioneDTO
				.map(r->Mapper.daRubricaAProprietarioAnnoCreazioneDTO(r))
				// Siccome devo trovare l'anno di creazione più vecchio(con l'anno recente) di una rubrica 
				// uso il .min() e comparo, per ogni oggetto r:Rubrica, il valore dell'attributo 'anno di creazione' 
				// trovando cosi il valore più vecchio
				.min(Comparator.comparingInt(r->r.getAnnoCreazione()))
				// Siccome sia min() che .max(), restituisce un Optional<T>, 
				// un contentitore, in questo caso la reference, può essere vuoto, in questo caso null
				// con questa clausola diciamo che se la reference è null restituimao null
				.orElse(null); 
		// Restituisco l'oggetto dto
		return dto;
	}

	// questo metodo restituisce una lista di interi che rappresentano gli anni di creazione delle rubriche in ordine crescente
	@Override
	public List<Integer> annoCreazioneByOrdered() {
		// tramite oggetto dao invoco il metodo selectAll()
		// Referenzio questa operazione con una reference di List che contiene oggetti Rubrica
		List<Rubrica> lista = dao.selectAll(); 
		// Avvio uno stream dati a partire dalla reference 'lista' e referenzio questa operazione con una reference List che contiene elementi Integer
		List<Integer> listaAnnoCreazione = lista.stream()
				// Per ogni oggetto r:Rubrica estraggo l'anno di creazione
				// Siccome lavoro su una lista che contiene tipi primitivi lavoro direttamente sulla entity
				// quindi non mi serve convertire gli oggetti della entity in oggetti DTO 
				.map(r->r.getAnnoCreazione())
				// Ordino gli anni di creazione in ordine crescente 
				.sorted()
				// storo questi valori in una lista
				.collect(Collectors.toList()); 
		// Restituisco la lista di interi
		return listaAnnoCreazione;
	}
	
	
	// metodo che restituisce oggetti ProprietarioNumContattiDTO 
	// quindi fa visualizzare il nome del proprietario + il numero totale di contatti nella rubrica, a partire dall'id della rubrica
	@Override
	public ProprietarioNumContattiDTO proprietarioNumeroContatti(int id) {
		// tramite oggetto dao invoco il metodo per selezionare la rubrica a partire dall'id
		// difatti passo come argomento della chiamata il parametro di input che rappresenta l'id della rubrica
		// Referenzio questa operazione tramite una reference r:Rubrica
		Rubrica r = dao.selectByid(id); 
		
		// Istanzio un oggetto di ProprietarioNumContattiDTO 
		// inizializzo gli attributi di questo DTO estraendo il nome del prorpietario e la size della lista contatti 
		// attraverso l'oggetto della rubrica 
		return new ProprietarioNumContattiDTO(r.getNomeProprietario(), r.getContatti().size());
		
		// Cosi facendo non ho bisogno del metodo statico di conversione dichiarato nel mapper
		// Perchè sto già convertendo gli oggetti della entity in oggetti DTO passando l'oggetto della entity per inizializzare gli attributi del DTO
	}
	
	
	// ================================= Funzionalità per una data Rubrica =======================
	
	@Override
	public ContattoTelefonicoDTO insertContatto(int idRubrica, ContattoTelefonicoDTO dto) {
		// Converto il DTO in Entity tramite il Mapper
	    ContattoTelefonico contatto = Mapper.daContattoDTOAContattoTelefonico(dto);
	    // Invoco il metodo del DAO passando l'id della rubrica e l'oggetto Entity
	    dao.insertContatto(idRubrica, contatto);
	    // Restituisco il DTO
	    return dto;
	}

	@Override
	public ContattoTelefonicoDTO selezionaContattoPerId(int idRubrica, int idContatto) {
		// Tramite oggetto dao invoco il metodo per selezionare il contatto
	    ContattoTelefonico c = dao.selezionaContattoPerId(idRubrica, idContatto);
	    ContattoTelefonicoDTO dto = Mapper.daContattoAContattoDTO(c); 
	    // Converto l'Entity in DTO e restituisco
	    return dto;
	}

	@Override
	public ContattoTelefonicoDTO cancellaContatto(int idRubrica, int idContatto) {
		// Tramite oggetto dao invoco il metodo per cancellare il contatto
	    ContattoTelefonico c = dao.cancellaContatto(idRubrica, idContatto);
	    // Converto l'Entity in DTO e restituisco
	    return Mapper.daContattoAContattoDTO(c);
	}

	@Override
	public List<ContattoTelefonicoDTO> selectAllContatto(int idRubrica) {
		// Tramite oggetto dao recupero tutti i contatti della rubrica
	    List<ContattoTelefonico> listaContatti = dao.selectAllContatto(idRubrica);
	    // Converto la lista di Entity in lista di DTO tramite stream
	    List<ContattoTelefonicoDTO> listaDTO =  listaContatti.stream()
	        .map(t -> Mapper.daContattoAContattoDTO(t))
	        .collect(Collectors.toList());
	    return listaDTO; 
	}

	@Override
	public int selectTotaleContattiInRubrica(int idRubrica) {
		 // Delego direttamente al DAO — è una semplice lettura senza logica di business
	    return dao.selectTotaleContattiInRubrica(idRubrica);
	}

	@Override
	public ContattoTelefonicoDTO selezionaContattoDalNumero(int idRubrica, String numeroTelefono) {
		// Tramite oggetto dao invoco il metodo per selezionare il contatto dal numero
	    ContattoTelefonico c = dao.selezionaContattoDalNumero(idRubrica, numeroTelefono);
	    // Converto l'Entity in DTO e restituisco
	    ContattoTelefonicoDTO dto =  Mapper.daContattoAContattoDTO(c);
	    return dto; 
	}

	
	@Override
	// questo metodo restituisce un dto di ContattoTelefonicoDTO
	// Accetta come parametri in input l'id della rubrica, l'id del contatto e i campi del contatto da aggiornare
	public ContattoTelefonicoDTO modificaContatto(int idRubrica,int idContatto, String nuovoNome, String nuovoCognome, String nuovoNumero, String nuovoGruppo, LocalDate nuovoAnnoNascita, boolean isPreferito ) {
		
		// Tramite l'oggetto dao invoco il metodo selezionaContattoPerId e passo come argomenti della chiamata i primi due parametri in input
		// Faccio referenziare questa chiamata da una reference c:ContattoTelefonico
		ContattoTelefonico c = dao.selezionaContattoPerId( idRubrica,  idContatto);
		// Se la reference punta a null
		if(c==null) {
			// Lancio una eccezione 
			throw new NullPointerException("Errore! Rubrica o Contatto non trovati"); 
		}
		// Altrimenti richiamo i setters dell'oggetto e aggiorno i campi 
		c.setNome(nuovoNome);
		c.setCognome(nuovoCognome);
		c.setNumTelefono(nuovoNumero);
		c.setGruppoTelefonico(nuovoGruppo);
		c.setDataNascita(nuovoAnnoNascita);
		c.setPreferito(isPreferito);
		// Richiamo metodo statico del Mapper che converte gli oggetti della entity ContattoTelefonico in oggetti di ContattoTelefonicoDTO
		// Referenzio questa chiamata con una reference dto:ContattoTelefonicoDTO
		ContattoTelefonicoDTO dto = Mapper.daContattoAContattoDTO(c); 
		// Restituisco l'oggetto
		return dto; 
	}

	
	@Override
	// Metodo che restituisce una lista di oggetti NomeCognomeGruppoContattoTelefonicoDTO
	// accetta come parametri di input l'id della Rubrica e il gruppo telefonico dei contatti 
	public List<NomeCognomeGruppoContattoTelefonicoDTO> cercaNomeCognome(int idRubrica,String gruppo) {
		// Tramite oggetto dao invoco il metodo selectById e gli passo come argomento il parametro idRubrica
		// Referenzio questa chiamata con un oggetto r:Rubrica 
		Rubrica r = dao.selectByid(idRubrica); 
		// Tramite oggetto r:Rubrica ottengo la lista di contatti nella rubrica
		// Referenzio questa estrazione con un oggetto listaContatti:List<ContattoTelefonico>
		List<ContattoTelefonico> listaContatti = r.getContatti(); 
		// A partire da questa lista avvio uno stream dati 
		// E referenzio questo stream con un oggetto di List che contiene oggetti di NomeCognomeGruppoContattoTelefonicoDTO
		// (questo DTO a parte serve per mandare al client una risposta completa senza campi settati null o 0(quindi con valori di defualt))
		List<NomeCognomeGruppoContattoTelefonicoDTO> listaNomiCognomi = listaContatti.stream()
				// Per ciascun oggetto t:ContattoTelefonico 
				// Estraggo il gruppo di appartenenza e controllo che sia uguale al parametro gruppo in input
				.filter(t -> t.getGruppoAppartenenza().equals(gruppo) )
				// Se la condizione viene verificata per ciascun oggetto filtrato 
				// Istanzio oggetti di NomeCognomeGruppoContattoTelefonicoDTO, inizializzando i campi tramite le chiamate ai getters della classe 
				// E inizializzo il campo gruppo passando il parametro gruppo al momento dell'istanziazione
				.map(t->new NomeCognomeGruppoContattoTelefonicoDTO(t.getNome(), t.getCognome(), gruppo))
				// Infine storo il risultato in una lista 
				.collect(Collectors.toList()); 
		// Restituisco la lista appena creata
		return listaNomiCognomi;
	}

	@Override
	// Questo metodo restituisce un long 
	// Accetta come parametri l'id della rubbrica e il gruppo telefonico 
	public long NumeroContattiDiUnGruppo(int idRubrica, String gruppo) {
		// Tramite oggetto dao invoco il metodo che seleziona le rubrica a partire dall'id
		// infatti come argomento passo l'idRubrica 
		// Referenzio questa invocazione con un oggetto r:Rubrica 
		Rubrica r = dao.selectByid(idRubrica); 
		// tramite l'oggetto r estraggo la lista dei contatti della Rubrica 
		// Referenzio questa operazione con un oggetto di List contenente oggetti di contattoTelefonico
		List<ContattoTelefonico> listaContatti = r.getContatti(); 
		// A partire da questa lista avvio uno stream 
		// E salvo questo stream in una variabile 
		long totContatti = listaContatti.stream()
				// Per ciascun oggetto t:ContattoTelefonico estraggo il gruppo di appartenenza e confronto che il valore sia uguale al valore del parametro gruppo in input
				.filter(t -> t.getGruppoAppartenenza().equals(gruppo))
				// Se la condizione è verificata, per ciascun oggetto filtrato, converto da entity a DTO 
				.map(t -> Mapper.daContattoAContattoDTO(t))
				// Dopodiché tramite metodo count() restituisco il numero totale degli elementi filtrati 
				.count();
		// Restituisco la variabile 
		return totContatti;
		
		// Per quanto riguarda il ritorno il count restituisce un long, non un int!!!!
		// Il motivo è: 
			//uno stream potrebbe teoricamente contenere un numero di elementi superiore al valore massimo di un int (circa 2 miliardi) 
		// In questo modo Java assicura di non andare in overflow 
	}

	@Override
	public boolean deleteGruppo(int idRubrica, String gruppo) {
		Rubrica r = dao.selectByid(idRubrica); 
		List<ContattoTelefonico> listaContatti = r.getContatti(); 
		boolean rimossi = listaContatti.removeIf(t ->t.getGruppoAppartenenza().equals(gruppo));
		
		return rimossi;
	}

	@Override
	public ContattoTelefonicoDTO modificaPreferito(int idRubrica, int idContatto ,boolean preferito) {
		ContattoTelefonico c = dao.selezionaContattoPerId(idRubrica, idContatto); 

		// Questo controllo è ridondante perche 
		//il metodo invocato tramite l'oggetto dao solleva un eccezzione 
		//se non trova il contatto a partire dal suo id
		// Diverso se il metodo restituiva null allora questo controllo può tornare utile
		
		//		if(c==null) {
//			throw new NullPointerException("Errore! Contatto o Rubrica non trovati"); 
//			
//		}
		// Se il contatto è già preferito
		if(c.isPreferito()) {
			// Sollevo un eccezzione
			throw new RuntimeException("Errore! Il contatto con id: " + c.getId() + " è gia preferito"); 
		}
		c.setPreferito(preferito);
		ContattoTelefonicoDTO dto = Mapper.daContattoAContattoDTO(c); 
		return dto;
	}

	@Override
	public List<ContattoTelefonicoDTO>  ricercaPreferiti(int idRubrica) {
		Rubrica r = dao.selectByid(idRubrica);
		List<ContattoTelefonico> listaContatto = r.getContatti(); 
		List<ContattoTelefonicoDTO> listaDTO = listaContatto.stream()
				.filter(t -> t.isPreferito())
				.map(t -> Mapper.daContattoAContattoDTO(t))
				.collect(Collectors.toList()); 
		return listaDTO; 
				
		
	}
	
	
	
	
	

	
	
	

}
