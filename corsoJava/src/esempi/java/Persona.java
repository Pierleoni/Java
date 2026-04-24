package esempi.java;

import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class Persona {
	private String nome; 
	private String cognome; 
	private LocalDate annoNascita; 
	private String cf;
	
	// aggiungo la clausola throws nel costruttore; 
	// in questo modo chi crea l'oggetto è forzato a gestire l'errore, quindi non passa inosservato
	public Persona(String nome, String cognome, LocalDate annoNascita, String cf) throws StringBoundException {
		
		this.setNome(nome);
		this.setCognome(cognome);
		this.setAnnoNascita(annoNascita);
	
		// viene inizializzato lo stato cf come argomento del setter di cf
		this.setCf(cf);
		
	} 
	
	
	
	
	
	
	public String getNome() {
		return nome;
	}






	public String getCognome() {
		return cognome;
	}






	public int getAnnoNascita() {
		return annoNascita.getYear();
	}






	public String getCf() {
		return cf;
	}






	public void setNome(String nome) {
		if(nome.equals("")) {
			throw new NullPointerException("Il campo non può essere lasciato vuoto"); 
		}
		
		this.nome = nome;
	}
	public void setCognome(String cognome) {
		if(cognome.equals("")) {
			throw new NullPointerException("Il campo non può essere lasciato vuoto"); 
		}
		
		this.cognome = cognome;
	}






	public void setAnnoNascita(LocalDate annoNascita) {
		if (annoNascita.getYear()==0) {
			throw new IllegalArgumentException("Errore! L'anno di nascita deve essere valorizzato"); 
		}
		if(annoNascita.getYear()<1900) {
			throw new IllegalArgumentException("Errore! L'anno di nascita deve essere maggiore o uguale a 1900");
		}
		this.annoNascita = annoNascita;
	}






	public void setCf(String cf) throws StringBoundException {
		if(cf.equals("")) {
			throw new NullPointerException("Errore! Il campo deve essere valorizzato"); 
		}
		if(cf.length()!=16) {
			throw new StringBoundException("Errore! Il codice fiscale " + cf + " deve essere lungo 16 caratteri"); 
		}
		Pattern p = Pattern.compile("[a-zA-Z]{6}[0-9]{2}[a-zA-Z][0-9]{2}[a-zA-Z][0-9]{3}[a-zA-Z]");
		Matcher m = p.matcher(cf); 
		if(!m.matches()) {
			throw new IllegalArgumentException("Il codice fiscale: " + cf + "non è valido"); 
			
		}
		this.cf = cf; 
	}

	
	
	// questo metodo calcola l'eta di una persona 
	public int calcolaEta() {
		// restituisco il risultato della sottrazione tra l'anno corrente e l'anno di nascita 
		return LocalDate.now().getYear() - this.getAnnoNascita(); 
	}


	@Override
	public String toString() {
		return "Persona :{ Nome : " + getNome() + ", Cognome : " + getCognome() + ", Anno di nascita() : "
				+ getAnnoNascita() + ", Codice Fiscale : " + getCf();
	}
	
	
	

}
