package esempi.java;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// implemento l'interfaccia Comparable 
public class Studente  extends Persona implements Comparable<Studente>   {
//	private String nome; 
//	private String cognome;   
	private String matricola;
	private LocalDate dataImm;
	
	
	
	
	public Studente(String nome, String cognome, LocalDate annoNascita, String cf ,String matricola, LocalDate dataImm) throws StringBoundException  {
		super(nome, cognome, annoNascita, cf); 
		this.setMatricola(matricola);
		this.setDataImm(dataImm);
	}
	
	

	public String getMatricola() {
		return matricola;
	}
	public int getDataImm() {
		return dataImm.getYear();
		
		
	
	
		
	}
	
	public void setMatricola(String matricola) throws StringBoundException {
		
		// se la lunghezza della matricola è maggiore di 6 caratteri 
		if(matricola.length()!=6) {
			// innalzo l'eccezzione personalizzata 
			throw new StringBoundException("La matricola deve essere di 6 cifre"); 
		}
			// tramite il metodo statico compile di Pattern, compilo la regex della matricola
			// faccio referenziare il pattern compilato dalla reference p:Pattern
			Pattern p = Pattern.compile("[0-9]{6}"); 
			// Controllo che l'oggetto p(il pattern) matcha con la matricola 
			Matcher m = p.matcher(matricola); 
			// Se m non matcha con la matricola 
			// il metodo matches() controlla che tutta la stringa rispetti il pattern.
			// find() cerca il pattern ovunque nella stringa
			if (!m.matches()) {
				// innalzo l'eccezzione personalizzata
				throw new StringBoundException("La matricola deve contenere solo cifre.");
			}
			this.matricola = matricola;
	}
		
	public void setDataImm(LocalDate dataImm) {
		if(dataImm.getYear()==0) {
			throw new NullPointerException("Errore! La data non può essere null"); 
		}
		if(dataImm.getYear()<1900) {
			throw new DateTimeException("Errore! L'anno: " + dataImm.getYear() + " non è valido"); 
		}
		this.dataImm = dataImm;
	}
	
	
	// definisco il metodo compareTo che ritorna un numero 
	// prende come parametro un oggetto di Studente
	public int compareTo(Studente stud) {
		// ordina gli studenti per il numero di matricola in ordine crescente
		// siccome nel setMatricola ho impostato la condizione per cui valido che la matricola deve avere un valore di 6 cifre numeriche 
		// non devo fare l'Integer.parseInt() 
		return this.getMatricola().compareTo(stud.getMatricola()); 
		
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(matricola);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Studente other = (Studente) obj;
		return Objects.equals(matricola, other.matricola); 
	}


	
	
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString()+ " numero di matricola: " + getMatricola() + " Data di immatricolazione: " + getDataImm() + "}";
	}
	
	
	
	
	

}
