package geometria;

import java.util.Scanner;

public class EsercizioGeometria {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Istanzio un oggetto della classe Scanner per permettere all'utente di inserire valori di input 
		Scanner sc = new Scanner(System.in); 
//		carattere per decidere se l'utente vuole continuare ad inserire valori per le rispettive figure geometriche
		char continua = 'y'; 
		// Finche la variabile continua è y
		while (continua == 'y') {
			// Chiedo all'utente che figura geometrica desidera
			System.out.println("Quale figura vuoi creare: Cerchio o Rettangolo? ");
			// variabile in cui salvo il carattere digitato al primo indice 
			char figura = sc.next().charAt(0);  
			// se il valore del carattere e diverso da r e da c 
			if (figura != 'r'&& figura!='c') {
				// restituisco un messaggio di errore
				System.err.println("Errore! I valori inseriti non sono validi");
				
			// se il valore è uguale a r = Rettangolo
			}else if (figura == 'r') {
				// l'utente sceglie il rettangolo
				// chiedo all'utente di inserire la base e l'altezza
				System.out.println("Inserire la base: "); 
				int base = sc.nextInt(); 
				System.out.println("Inserire l'altezza: ");
				int altezza = sc.nextInt(); 
				// istanzio un oggetto della classe Rettangolo e passo come argomenti dell'oggetto le due variaibli base e altezza
				Rettangolo r = new Rettangolo(base, altezza);
				// chiedo all'utente se vuole calcolare l'area o il perimetro
				System.out.println("Vuoi calcolare l'area (digita \'a\') o il perimetro (digita \'p\')");
				// come per figura; salvo in questa variabile la lettura del primo carattere, alla prima posizione, inserito dall'utente
				char scelta = sc.next().charAt(0); 
				// se scelta è a = Area
				if (scelta == 'a') {
					// stampo il risultato del metodo calcolaArea() della classe Rettangolo
					System.out.println("Area = " + r.calcolaArea());
					// senno se scelta è p = Perimetro 
				}else if(scelta == 'p') {
					// stampo in console il risultato del metodo calcoloPerimetro() della classe Rettangolo
					System.out.println("Perimetro = " + r.calcolaPerimetro());
				// in caso in cui l'utente digita un altro carattere stampo in output questo messaggio	
				}else {System.out.println("Opzione non valida");}
				
				
			}
			else if (figura == 'c') {
				//L'utente sceglie il cerchio
				System.out.println("Inserisci il raggio: ");
				double radius = sc.nextDouble(); 
				Cerchio c = new Cerchio (radius); 
				System.out.println("Vuoi calcolare l'area (digita \'a\') o il perimetro (digita \'p\') ");
				char scelta = sc.next().charAt(0); 
				if (scelta == 'a') {
					System.out.println("Area = " + c.calcolaArea());
				}else if (scelta == 'p') {
					System.out.println("Perimetro = " + c.calcolaPerimetro());
				}else {
					System.out.println("Opzione non valida.");
					}
				
			}
			// ogni volta che l'utente ha finito di calcolare l'area o il perimetro di queste due figure stampo questo messagio
            System.out.println("Vuoi creare un'altra figura? (y/n)");
            // anche qui leggo la prima parola, alla posizione 0, inserita dall'utente
            // se continua = y allora il flusso ritorna all'inizio
            continua = sc.next().charAt(0);
		}
		// se continua = n esco dal ciclo e chiudo l'input
		sc.close();
		// e stampo questo messaggio di terminazione
		System.out.println("Programma terminato.");
		}
	}


