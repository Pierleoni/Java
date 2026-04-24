package esempi.java;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Corso {
	private String nome; 
	private LocalDate inizio; 
	private LocalDate fine; 
	private String codiceCorso; 
	private int cfu; 
	// Il corso has-a gli studenti
	// quindi lo studente una volta immatricolato non sa a quale corso è iscritto
	// ma il corso sa quali studenti vi afferiscono 
	private List<Studente> studenti = new ArrayList<Studente>(); 
	
	// Il corso has-a il professore titolare
	// il professore non sa a quale corso insegna 
	// ma il corso sa qual'è il professore titolare 
	// evito la molteplicita a molti(0..*) 
	private Professore professore;

	public Corso(String nome, LocalDate inizio, LocalDate fine, String codiceCorso, int cfu, Professore professore) {
		
		this.setNome(nome);
		this.inizio = inizio;
		this.fine = fine;
		this.setCodiceCorso(codiceCorso);
		this.setCfu(cfu);
		this.setProfessore(professore);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome.equals("")) {
			throw new NullPointerException("Errore! Il valore: " + nome + " non è valido"); 
		}
		this.nome = nome;
	}

	public LocalDate getInizio() {
		return inizio;
	}

	public void setInizio(LocalDate inizio) {
		if(inizio.getYear()<1900) {
			throw new DateTimeException("Errore! Il valore: " + inizio.getYear() + " non è valido"); 
		}
		this.inizio = inizio;
	}

	public LocalDate getFine() {
		return fine;
	}

	public void setFine(LocalDate fine) {
		this.fine = fine;
	}

	public String getCodiceCorso() {
		return codiceCorso;
	}

	public void setCodiceCorso(String codiceCorso) {
		if (codiceCorso.length()!=6) {
			throw new IllegalArgumentException("Errore! Il codice del corso deve essere di 6 caratteri"); 
		}
		
		Pattern p = Pattern.compile("[A-Z]{3}[0-9]{3}"); 
		Matcher m = p.matcher(codiceCorso); 
		if (!m.matches()) {
			throw new IllegalArgumentException("Errore!Il codice corso:" + codiceCorso + " non è valido");
		}
		
		this.codiceCorso = codiceCorso;
	}

	public int getCfu() {
		return cfu;
	}

	public void setCfu(int cfu) {
		if (cfu<3||cfu>12) {
			throw new IllegalArgumentException("Errore! I CFU devono essere compresi tra \"3\" e \"12\"");
		}
		
		if(cfu%3!=0) {
			throw new IllegalArgumentException("Errore! I CFU devono essere multipli di 3");
		}
		this.cfu = cfu;
	}

	public Professore getProfessore() {
		return professore;
	}

	public void setProfessore(Professore professore) {
		if(professore.equals(null)) {
			throw new NullPointerException("Errore! Il corso deve avere il professore titolare.");
		}
		this.professore = professore;
	}

	public List<Studente> getStudenti() {
		return studenti;
	} 
	
	
	
	
	
	
	
	
	
	
}
