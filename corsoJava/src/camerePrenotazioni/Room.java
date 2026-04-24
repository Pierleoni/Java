package camerePrenotazioni;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

public class Room {
	private int numero;
	private ArrayList<Prenotazione> reservation; 

	public Room(int numero) {
		
		this.setNumero(numero);
		this.reservation = new ArrayList<Prenotazione>();
	};

	public int getNumero() {
		return numero;
	};
	
	

	public void setNumero(int numero) {
		if (numero >= 100 && numero <=599) {
			
			this.numero = numero;
		}else {
			System.err.println("Errore! Il numero della stanza deve essere compreso tra 100 e 599");
		}
		
	}

	
	public ArrayList<Prenotazione> getReservation() {
		return reservation;
	}

	
	// metod che gestisce una prenotazione
	// come parametri accetta il nome del cliente, la data di inizio della prenotazione e la data di fine 
	public Prenotazione reserve(String nome, int inizio, int fine) {
		// itero su ogni oggetto di prenotazione dell' ArrayList reservation  
		for (Prenotazione prenotazione : reservation) {
			// se il valore dell parametro inizio è maggiore o uguale alla data di check-in della prenotazione
			// E il valore dell parametro inizio è minore o uguale alla data di check-out dell'ogetto prenotazione
			// Oppure il valore del parametro fine è maggiore o uguale alla data di check-in della prenotazione
			// E il valore del parametro fine è minore o uguale alla data di check-out di prenotazione
			if((inizio>=prenotazione.getDataInizio() && inizio <=prenotazione.getDataFine()) ||(fine>=prenotazione.getDataInizio() && fine<=prenotazione.getDataFine()) ) {
				// stampo in output un messaggio di errore
				System.err.println("Errore! La stanza non è disponibile");
				// E ritorno null 
				return null;
			};
				 
				
			}
			// fuori dal ciclo istanzio l'oggetto pren:Prenotazione
			Prenotazione pren = new Prenotazione(nome, inizio, fine);
			// ritorno l'oggetto 
			return pren; 	
		};
		
		
		@Override
	public int hashCode() {
		return Objects.hash(numero, reservation);
	}

	@Override
	// Questo metodo equals prende come parametro un istanza di object
	public boolean equals(Object obj) {
		// Primo controllo: controlla che l'oggetto di questa classe (this) sia uguale all'oggetto preso in input
		// in sostanza controlla che il this e il parametro obj puntano alla stessa reference in memoria 
		if (this == obj)
			// e restituisce true 
			return true;
		// secondo controllo se l'oggetto che viene chiamato (quindi obj) è null 
		if (obj == null)
			// ritorna false
			return false;
		// terzo controllo: tramite il getClass della superclasse Object, controlla se la classe di appartenza del this è diversa dalla classe dell'istanza obj, passata come parametro 
		if (getClass() != obj.getClass())
			// ritorna false
			return false;
		// se nessuna di queste condizioni è verificata:
		// istanzia un nuovo oggetto di room e lo assegna al casting dell'oggetto obj
		Room other = (Room) obj;
		// restiuisce un booleano tramite la condizione: 
		// se l'attributo this.numero è uguale a l'attributo numero dell'istanza 'other' **e** 
		return numero == other.numero && Objects.equals(reservation, other.reservation);
	}

		public ArrayList<Prenotazione> reservation() {
			Collections.sort(this.reservation);
			return reservation;
			
		}

		@Override
		public String toString() {
			return "Room :{ numero : " + numero + ", reservation : " + reservation + "}";
		}

		
		
		
	}

