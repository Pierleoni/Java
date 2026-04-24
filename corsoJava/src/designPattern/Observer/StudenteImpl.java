package designPattern.Observer;

import java.util.Random;
// classe Concreta dell'osservatore
// estende la super classe Thread ed implementa l'interfaccia Observer 
public class StudenteImpl  extends Thread implements Observer {
	// Attributi  che andranno inizializzati nel costruttore 
	private String nome, cognome;
	// Attributi inizializzato con valori di default
	private int risposte = 0; 
	private boolean testTerminato = false; 
	// Attributo che implementa l'aggregazione con la sotto classe concreta del Subject
	private Timer t; 
	
	
	
	// Costruttore della classe che come parametri prende il nome, cognome e la reference della sotto classe Timer
	public StudenteImpl(String nome, String cognome,Timer t) {
		// Inizializzo gli attributi 
		this.setNome(nome);
		this.setCognome(cognome);
		this.t = t; 
		
	}

	// Metodo getter per il nome 
	public String getNome() {
		return nome;
	}

	// Metodo Setter per il nome 
	public void setNome(String nome) {
		if(nome==null||nome.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Nome\" è vuoto. "); 
		}
		this.nome = nome;
	}




	// Getter per il cognome 
	public String getCognome() {
		return cognome;
	}




	// Setter per il cognome 
	public void setCognome(String cognome) {
		if(cognome==null||cognome.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Cognome\" è vuoto. "); 
		}
		this.cognome = cognome;
	}
	
	// Metodo getter per l'oggetto t:Timer
	public Timer getT() {
		return t;
	}




	// Getters per i metodi inizializzati a default
	public int getRisposte() {
		return risposte;
	}


	public boolean isTestTerminato() {
		return testTerminato;
	}

	// metodo che annuncia il risultato del test 
	// stampando il nome, cognome e il numero di risposte 
	public void annunciaRisultato() {
		System.out.println("Lo studente: " + getNome() + getCognome() + " .\nHa risposto a: " + getRisposte() + " risposte");
	}
	
	// metodo dell'interfaccia Observer
	@Override
	public void update() {
		// Setta il valore dell'attributo booleano da false a true
		this.testTerminato = true; 
		// Stampa un messaggio 
		System.out.println("Lo studente: " + getNome() + getCognome() + " ,ha ricevuto la notifica: TEMPO SCADUTO!");
		// Invoco il metodo annunciaRisultato()
		annunciaRisultato();
		
	}
	
	// metodo ovverridato della classe padre Thread
	@Override
	public void run() {
		// Stampo un messaggio 
		System.out.println("Inizia il test");
		// Istanzio un oggetto Random 
		Random r = new Random(); 
		// Fin tanto che testTerminato = false e l'attributo t:Timer tempoScaduto = false 
		while (!testTerminato && !t.isTempoScaduto()) {
			try {
				// Simulo la randomizzazione delle risposte date dallo studente 
				int tempoRisp = 500 + r.nextInt(1000);
				// "Addormento" il Thread in base al valore di tempoRisp
				Thread.sleep(tempoRisp);
				// Aggiorno il valore di risposte, che quindi diventa il contatore del ciclo While 
				risposte++; 
			// Se venisse sollevata una eccezzione 
			// La catturo con il catch
			}catch(Exception e) {
				// Ed esco dal ciclo 
				break; 
			}
		}
		
	}
	

}
