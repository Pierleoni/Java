package esempi.java;

import java.time.LocalDate;

import java.time.Month;

public class Test {

	public static void main(String[] args) throws StringBoundException {
		// TODO Auto-generated method stub
		LocalDate annoNascitaStudente = LocalDate.of(2000, Month.APRIL, 24); 
		LocalDate dataImmatricolazione = LocalDate.of(2020, Month.OCTOBER, 3);
		Studente s = new Studente("Mario", "Esposito", annoNascitaStudente, "MRASST00D24H493G", "001567", dataImmatricolazione); 
		
		System.out.println(s);
		
		
		LocalDate annoNascitaProf = LocalDate.of(1983, Month.AUGUST, 12); 
		LocalDate annoAssunzione = LocalDate.of(2017, Month.SEPTEMBER, 20);
		Professore p = new Professore("Carlotta", "Pittori", annoNascitaProf, "CRLPTR83M52L219E", 2_500, annoAssunzione);
		
		System.out.println(p);
		
		System.out.println("Anni di servizio rimanenti: " + p.calcolaAnniServiziRimanenti() + " anni");
		
		
		
	}

}
