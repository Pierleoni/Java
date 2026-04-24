package MorraCinese;

import java.util.Random;
import java.util.Scanner;

public class EsMorraCinese {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		Random rand = new Random();

		while (true) {

			System.out.println("Inserisci la tua mossa (0 = Sasso, 1 = Carta, 2 = Forbici): ");
			int giocatore = in.nextInt();
			int computer = rand.nextInt(3);

			System.out.println("Giocatore: " + giocatore);
			System.out.println("Computer: " + computer);

			// Verifica del risultato
			if (giocatore == computer) {
				System.out.println("Pareggio!");
			} else if ((giocatore == 0 && computer == 2) || (giocatore == 1 && computer == 0)
					|| (giocatore == 2 && computer == 1)) {
				System.out.println("Hai vinto!");
			} else {
				System.out.println("Hai perso!");
			}

			// Verifica se continuare
			System.out.println("Vuoi giocare ancora? (s per sì, qualsiasi altro tasto per uscire)");
			char risposta = in.next().charAt(0);

			if (risposta != 's') {
				break;
			}
		}

		System.out.println("Gioco terminato.");
		in.close();
	}
}
