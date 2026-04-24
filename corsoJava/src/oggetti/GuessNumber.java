package oggetti;

import java.util.Scanner;
import java.util.Random;
//import java.util.Random.*;

public class GuessNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Istanzio un oggetto random di Random
		Random random = new Random(); 
		// dichiaro la variabile max; con questa variabile decido il tetto massimo di iterazioni randomiche
		int max = 10;
		// la variabile r punta alla generazione di un numero casuale da 1 a 11 (escluso)
		// random.nextInt(): genera un numero casuale maggiore o uguale a 0 strettamente minore del valore passato come arogmento
		// in questo caso la variabile max 
		// il +1 fa in modo che il range sia da 1 a 10; 
		// perché nextInt() parte sempre da 0 
		int r = random.nextInt(max)+1; 
		// Debug
		System.out.println(random.nextInt(max)+1);
		// istanzio un oggetto sc della classe Scanner
		Scanner sc = new Scanner(System.in);
		
		// variabile per il numero di tentativi inizializzata a zero
		int tentativi = 0; 
		while (true) {
			// a ogni iterazione del ciclo stampo in output il messaggio
			System.out.println("Indovina il numero: ");
			// variabile in cui salvo l'input dell'utente
			int guess = sc.nextInt(); 
			// ad ogni iterazione aumento di una unità la variabile tentativi
			tentativi +=1; 
			// Se il nuemro inserito dall'utente è più grande del nuemro generato randomicamente
		if (guess>r) {
			// Stampo in console il messaggio di errore
			System.err.println("Troppo grande, riprova con un numero minore");
			// skippo alla prossima iterazione
			continue;
			
			// se il numero inserito dall'utente è più piccolo rispetto al numero generato randomicamente
		}else if (guess<r) {
			// stampo in console il messaggio di errore
			System.err.println("Troppo piccolo, riprova con un numero maggiore");
			continue; 
			// Altriemti se il numero inserito dall'utente è uguale al numero generato randomicamente 
		}else {
			// stampo in console il messaggio di successo + il numero di tentativi 
			System.out.println("Esatto! Hai indovinato con " + tentativi + " tentativi");
			// interrompo il ciclo
			break; 
		
	}
		}
}}
