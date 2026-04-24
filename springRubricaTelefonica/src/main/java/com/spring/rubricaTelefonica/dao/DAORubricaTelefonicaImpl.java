package com.spring.rubricaTelefonica.dao;

import java.util.ArrayList;


import java.util.HashMap;
import java.util.List;
import java.util.Map;


import javax.management.openmbean.KeyAlreadyExistsException;

import org.springframework.stereotype.Repository;


import com.spring.rubricaTelefonica.entity.ContattoTelefonico;
import com.spring.rubricaTelefonica.entity.Rubrica;

// questa annotation si mette sulla classe concreta del DAO 
// Segnala a Spring che questa classe si occupa dell'accesso ai dati
@Repository
// Questa classe è la classe concreta dell'interfaccia DAO
// comunica direttamente con il DB infatti manipola direttamente gli oggetti delle entity
public class DAORubricaTelefonicaImpl implements DAORubricaTelefonica {
	// Istanzio un hashmap che contiene integer(gli id della rubrica) e gli oggetti della entity rubrica
	Map<Integer, Rubrica> mappaRubrica = new HashMap<Integer, Rubrica>(); 
	
	
	// ===============================Funzionalità relative alle rubriche=============================
	// metodo per inserire una rubrica nella mappa
	// accetta come parametro di input un oggetto di Rubrica
	// non restituisce nulla
	@Override
	public void insert(Rubrica rub) {
		// Se l'id(la chiave) della rubrica è gia presente nella mappa
		if(mappaRubrica.containsKey(rub.getId())) {
			// Lancio un eccezzione
			throw new KeyAlreadyExistsException("Errore! La chiave: " + rub.getId() + " già esiste nella mappa"); 
		}
		// Altrimenti aggiungo l'id(chiave) e l'oggetto rub:Rubrica(valore) alla mappa
		mappaRubrica.put(rub.getId(), rub); 
		// Stampo in output questo messaggio
		System.out.println("Successo! La rubrica: " 
		+ rub.getId() + " ," 
		+ rub.getNomeProprietario() + " ," 
		+ rub.getAnnoCreazione() + 
		" ,lista contatti: " + rub.getContatti().size() + "." 
		+ " \nè stata creata con successo");
	}
	// Metodo che restituisce oggetti Rubrica e accetta come parametro di input l'id della rubrica
	// in sostanza seleziona una rubrica a partire dal suo id
	@Override
	public Rubrica selectByid(int id) {
		// estraggo l'id della rubrica passando il parametro della funzione come argomento del metodo .get()
		// Referenzio questa chiamata con una reference di Rubrica 
		Rubrica r  = mappaRubrica.get(id);
		// Se la reference punta a null
		if(r==null) {
			// Lancio una eccezione 
			throw new RuntimeException("ID inesistente!"); 
		}
		//Altrimenti ritorno l'oggetto
		return r; 
	}

	// Metodo che ritorna una lista contente oggetti Rubrica
	@Override
	public List<Rubrica> selectAll() {
		// Istanzio un oggetto ArrayList e la inizializzo estrando i valori della mappa 
		// Restituisco l'arrayList
		return new ArrayList<Rubrica>(mappaRubrica.values()); 
	}

	
	// Metodo per cancellare una rubrica a partire dal suo id 
	// Restituisce la rubrica cancellata
	@Override
	public Rubrica delete(int id) {
		// Se la mappa contiene già l'id(la chiave)
		if(!mappaRubrica.containsKey(id)) {
			// Lancio una eccezione 
			throw new RuntimeException("ID inesistente"); 
		}
		//Altrimenti rimuovo la rubrica associata a quell'id passando il parametro in input come argomento del metodo .remove()
		// Referenzio questa operazione con una Reference di Rubrica 
		Rubrica r = mappaRubrica.remove(id); 
		// E restituisco l'oggetto r:Rubrica
		return r;
	}

	
	
	// ============================Funzionalità per una data rubrica==========================
	
	// TODO: Commentare i passaggi dei metodi
	// metodo per inserire un contatto a partire dal id della rubrica 
	// accetta come parametro l'id della rubrica e un oggetto di ContattoTelefonico
	@Override
	public void insertContatto(int idRubrica, ContattoTelefonico contatto) {
		// invoco il metodo selectByid e gli passo come argomento l'id della rubrica 
		// referenzio questo chiamata con una reference r:Rubrica 
		Rubrica r = selectByid(idRubrica); 
		// estraggo la lista di contatti dalla entity rubrica 
		// e la salvo in una reference di List che contiene oggetti di ContattoTelefonico
		List<ContattoTelefonico> listaContatti =  r.getContatti(); 
		
		
		// Se la lista contiene già l'oggetto contatto:ContattoTelefonico
		if(listaContatti.contains(contatto)) {
			// Sollevo un RuntimeException
			throw new RuntimeException("Errore! Il contatto è già presente nella lista dei contatti"); 
		}
		
		// ALtrimenti aggiungo l'oggetto alla lista 
		listaContatti.add(contatto); 
		// E stampo un messaggio di successo estranendo i campi dell'oggetto tramtite i getters
		System.out.println("Il contatto: " 
				+ contatto.getId() + 
				" ," + contatto.getNome() + " ," + contatto.getCognome() + 
				" ," + contatto.getGruppoAppartenenza()+
				 " ," + contatto.getNumTelefono() +  " ," + contatto.getGruppoAppartenenza()+ " ," 
				+ contatto.getDataNascita().getYear() + " ," + contatto.isPreferito() );
				
	}
	
	// metodo per selezionare un contatto a partire dal suo id 
	// Restittuisce un oggetto c:ContattoTelefonico
	// Accetta come parametri in ingresso un idRubrica e l'id del contatto 
	@Override
	public ContattoTelefonico selezionaContattoPerId(int idRubrica, int idContatto) {
		// invoco il metodo per selezionare la rubrica a partire dal suo id, e gli passo come argomento l'idRubrica in input
		// Referenzio questa chiamata tramite una reference r:Rubrica
		Rubrica r = selectByid(idRubrica); 
		// Estraggo la lista dei contatti dalla entity Rubrica 
		// Referenzio questa estrazione tramite una reference di List che deve contenere oggetti di ContattoTelefonico
		List<ContattoTelefonico> listaContatti = r.getContatti(); 
		
		// Itero su ciascun oggetto c:ContattoTelefonico nella listaContatti
//		for (ContattoTelefonico c : listaContatti) {
		// se il valore dell'id dell'oggetto è uguale al valore del parametro idContatto
//			if(c.getId() == idContatto) {
				// Restituisco l'oggetto
//				return c;   
//			}
//			
//		}
		// Altrimenti sollevo un eccezzione
//		throw new RuntimeException("Contatto con id: " + idContatto + " non trovato."); 
		
		// Metodo alternativo: 
		// Avvio uno stream dati a partire dalla listaContatti
		// Referenzio questo stream con una reference c:ContattoTelefonico
		ContattoTelefonico c =  listaContatti.stream()
				// Per ciascun oggetto contatto:ContattoTelefonico estraggo l'id e confronto il valore dell'attributo estratto 
				// con il parametro in input  
				// Se la condizione è rispettata filtro l'oggetto dalla lista 
				.filter(contatto ->contatto.getId()==idContatto)
				.peek(t -> System.out.println("Valore filtrato: " + t))
				// E restituisco la prima corrispondenza dell'oggetto che rispetta il controllo fatto nel .filter
				.findFirst()
				// oppure se non viene trovata la prima corrispondenza, sollevo un eccezzione 
				// questo metodo è corrispondente a .orElse(null), tuttavia in applicazioni bussiness si preferisce sollevare eccezioni anizché restituire null.
				.orElseThrow(()->new RuntimeException("Contatto con id: " + idContatto + " non trovato.")); 
		// Restituisco l'oggetto		
		return c; 
	}
	
	
	// Metodo per cancellare un contatto
	// Restituisce un oggetto ContattoTelefonico
	// Accetta come parametri l'id della rubrica e l'idContatto 
	@Override
	public ContattoTelefonico cancellaContatto(int idRubrica, int idContatto) {
		// Seleziono la rubrica a partire dal suo id 
		// Referenzio questa operazione con una reference di r:Rubrica 
		Rubrica r = selectByid(idRubrica); 
		// Estraggo la lista dei contatti dall'oggetto rubrica 
		// E la referenzio con un oggetto List 
		List<ContattoTelefonico> lista = r.getContatti(); 
		// Avvio uno stream dei dati a partire dalla lista dei contatti 
		// E referenzio questa operazione con una reference c:ContattoTelefonico 
		ContattoTelefonico c = lista.stream()
				// Per ciascun oggetto t:ContattoTelefonico confronto il valore del suo id con il parametro del id del contatto
				.filter(t -> t.getId() == idContatto )
				// Se i valori corrispondo restituisco la prima corrispondenza
				.findFirst()
				// Se la condizione di filtraggio non viene verificata solleva un eccezione
				.orElseThrow(() -> new RuntimeException("Contatto con id: " + idContatto + " non trovato"));
		// una volta trovato il contatto lo rimuovo dalla lista
		lista.remove(c);
		// E restituisco l'oggetto rimosso dalla lista
		return c; 
	}
	
	@Override
	public List<ContattoTelefonico> selectAllContatto(int idRubrica){
		Rubrica r = selectByid(idRubrica); 
		List<ContattoTelefonico> listaContatti = r.getContatti(); 
		return listaContatti; 
	}
	
	@Override
	public int selectTotaleContattiInRubrica (int idRubrica){
		Rubrica r = selectByid(idRubrica); 
		List<ContattoTelefonico> listaContatti = r.getContatti(); 
		int totaleContatti = listaContatti.size(); 
		return totaleContatti; 
		
				
	}
	
	//Visualizza il contatto con un dato numero

	@Override
	public ContattoTelefonico selezionaContattoDalNumero(int idRubrica, String numeroTelefono) {
		Rubrica r = selectByid(idRubrica); 
		List<ContattoTelefonico> listaContatti = r.getContatti(); 
		ContattoTelefonico c = listaContatti.stream()
				.filter(t -> t.getNumTelefono() == numeroTelefono )
				.findFirst()
				.orElseThrow(()->new RuntimeException("Errore! Il numero di telefono del contatto: " + numeroTelefono + " non è stato trovato")); 
		return c;
	}
	
	
}
