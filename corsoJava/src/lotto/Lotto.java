package lotto;

import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;

public class Lotto {

	
	public static void main(String[] args) {
//		Dichiaro HashSet di interi per storare i numeri giocati dal giocatore
		HashSet<Integer> giocata = new HashSet<Integer>();
		// dichiaro HashSet di interi per storare i numeri estratti
		HashSet<Integer> estrazione = new HashSet<Integer>();
		// istanzio un oggetto Random generatore
		Random generatore = new Random();
		
		// fin tanto che la size dell' HashSet estrazione è minore di 5 
		while (estrazione.size()<5) {
			// aggiungo all' HashSet estrazione i numeri casuali da 1 a 90 incluso
			estrazione.add(generatore.nextInt(1,90+1));
			
		};
		
		// Stampo i l'HashSet dei numeri estratti 
		System.out.println("Numeri estratti: " + estrazione);
		
		// Istanzio oggetto di Scanner
		Scanner sc = new Scanner(System.in);
		// Stampo una stringa
		System.out.println("Quanti numeri vuoi giocare");
		// prompt per l'inserimento dei numeri totali che l'utente vuole giocare
		int n = sc.nextInt();
		// Stampo in video i numeri inseriti dall'utente
		System.out.println("Gioca i tuoi numeri: " + n);
		
		// fin tanto che la size della giocata è minore del totale dei numeri che si vuole giocare
		while (giocata.size()<n) {
			// prompt di inserimento dei numeri dell'utente 
			int input = sc.nextInt();
			
			// se input non è compreso tra 1 e 90
			if (!(input>=1 && input<=90)) {
				// stampo il un messaggio di errore
				System.err.println("Errore! Il numero deve essere compreso tra 1 e 90 incluso!");
			// inoltre se i numeri messi in input sono già presenti nell' HashSet giocata 
			}else if (giocata.contains(input)){
				// stampo messaggio di errore
				System.err.println("Numero già presente");
			}else {
				// altrimenti aggiungo i numeri scelti all'HashSet Giocata 
				giocata.add(input);
			}
			
		};
		// stampo l'HashSet giocata 
		System.out.println("Numero giocata: " + giocata);
		// se i valori dell'HashSet estrazione sono uguali ai valori di giocata
		if (estrazione.equals(giocata)){
			// stampo la stringa di vincita
			System.out.println("Hai vinto");
		}else {
			// altrimenti stampo "Ritenta"
			System.out.println("Ritenta");
		}
	}

}
