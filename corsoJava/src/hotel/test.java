package hotel;

import java.util.ArrayList;
import java.util.List;

public class test {
	// 1. Calcola il numero totale di posti letto dell’hotel

	static int calcolaNumeriPosti(ArrayList<Room> hotel){
		int tot = 0;
		for (Room room : hotel) {
			tot+=room.getNumeroPostiLetto();
			
		}
		return tot; 
	};
	
	// 2. Calcola il numero totale di posti letto per piano
	static void calcolaNumeriPostiPerPiano(ArrayList<Room> hotel) {
		
		int totalePosti = 0; 
		int totalePostiPrimoPiano = 0; 
		int totalePostiSecPiano = 0; 
		for (Room room : hotel) {
			totalePosti+=room.getNumeroPostiLetto();
			if(room.getPiano() == 1) {
				totalePostiPrimoPiano+=room.getNumeroPostiLetto();
				
			}else if(room.getPiano()==2) {
				totalePostiSecPiano+=room.getNumeroPostiLetto();
				
			}else {
				totalePosti+=room.getNumeroPostiLetto();
				 
			}
			
		}
		System.out.println("Totali posti:" + totalePosti + " ,Totale posti letto per il primo piano:" + totalePostiPrimoPiano + " ,totale posti secondo piano:" + totalePostiSecPiano);
		
	};
	
	// 3. Calcola il numero di camere doppie per piano

	static void calcolaNumeroDoppie(ArrayList<Room> arr) {
		
		int doppiePrimoPiano = 0;
		int doppieSecPiano = 0;
		
		int tot = 0;
		for (Room room : arr) {
			tot+=room.getNumeroPostiLetto();
			if(room.getNumeroPostiLetto() == 2 && room.getPiano() == 1) {
				doppiePrimoPiano++;
			}else if(room.getNumeroPostiLetto() ==2 && room.getPiano()==2) {
				doppieSecPiano++; 
			};
		}
		System.out.println("Totale posti letto:" + tot + " ,totale camere doppie a primo piano:" + doppiePrimoPiano + " ,totale camere doppie secondo piano:" + doppieSecPiano);
	};

	//4. Cerca una camera doppia al primo piano (la prima che corrisponde al criterio)
	// dichiaro metodo che accetta come parametro l'arrayalist di oggetti Room
	static void searchDoubleRoomFl(ArrayList<Room> a) {
		// dichiaro e inizializzo flag booleano a false 
		boolean esito = false;
		// Per ciascun oggetto di Room nell'ArrayList a
		for (Room room : a) {
			// se il numero di posti letto è 2 e il piano della stanza è uguale a 1
			if(room.getNumeroPostiLetto()==2 && room.getPiano()==1) {
				// aggiorno il flag booleano a true 
				esito = true;
				// stampo in output il valore di esito + stringa
				System.out.println(esito + " :stanza trovata");
				// e stampo anche il primo oggetto di Room che corrisponde alla prima corrispondenza del criterio
				System.out.println(room);
				// ed esco dal ciclo
				break;
				
			}
			
		}
		// se l'esito è false
		if(esito == false) {
			
			// stampo in output il valore del flag booleano + stringa personalizzata
			System.err.println(esito + " :stanza non trovata");
		}
	};
	
	//5. Cerca una camera doppia al secondo piano (la prima che corrisponde al criterio)
	// dichiaro metodo che accetta in input un ArrayList di oggetti Room
	static void searchDoubleSecFl(ArrayList<Room> a) {
		// dichiaro e inizializzo variabile booleana a false
		boolean esito = false;
		// itero per ciascun oggetto di Room nell'Array a
		for (Room room : a) {
			// se il numero di posti letto è uguale a 2 e il numero del piano della stanza è uguale a 2
			if (room.getNumeroPostiLetto() == 2 && room.getPiano() == 2) {
				// aggiorno esito a true
				esito = true;
				// stampo in output l'esito e la stanza 
				System.out.println(esito + " :stanza trovata." + "\n" + room);
				// esco fuori dal ciclo
				break;
			}
			
		};
		// se esito è false
		if (esito == false) {
			// stampo in output il valore di esito + stringa personalizzata
			System.err.println(esito + " : stanza non trovata");
		};
	};
	
	
	//6. Cerca una camera quadrupla al primo piano (la prima che corrisponde al criterio)
	
	static void searchQuadRoomStFl(ArrayList<Room> a) {
		boolean esito = false; 
		for (Room room : a) {
			if(room.getNumeroPostiLetto() == 4 && room.getPiano() == 1) {
				esito = true;
				System.out.println(esito + " :stanza non trovata" + "\n" + room);
				break;
				
			}
		}
		if(esito == false) {
			System.err.println(esito + " :stanza non trovata");
		}
	}; 
	
	
	//7. Cerca una camera quadrupla al secondo piano (la prima che corrisponde al criterio)

	static void searchQuadRoomSecFl(ArrayList<Room> a) {
		boolean esito = false; 
		for (Room room : a) {
			if (room.getNumeroPostiLetto() == 4 && room.getPiano() == 2) {
				esito = true; 
				System.out.println(esito + " :stanza trovata" + "\n" + room);
			}; 
			
		}; 
		if(esito == false) {
			System.out.println(esito + " :stanza non trovata");
		}
	};
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// camera doppia N. 100 al primo piano 
		Room cameraDoppia = new Room(100, 1, 2);
//		System.out.println(r1.getNumero());
		//Camera tripla N. 112 al primo piano
		Room cameraTripla = new Room(112, 1, 3); 
		
		//Camera doppia N. 124 al primo piano
		Room cameraDoppia1 = new Room(124, 1, 2);
		
		//Camera tripla N. 111 al primo piano
		Room cameraTripla1 = new Room(111, 1,3);
		
		//Camera quadrupla N. 201 al secondo piano
		Room cameraQuadrupla = new Room(201, 2, 4); 
		
		// Camera quadrupla N. 210  al secondo piano
		Room cameraQuadrupla1 = new Room(210, 2,4);
		
		//Camera doppia N. 205 al secondo piano
		Room cameraDoppia2 = new Room(205,2,2); 
		
		//Camera tripla N. 222 al secondo piano
		Room cameraTripla2 = new Room(222, 2,3);
		
		ArrayList<Room> hotel = new ArrayList<Room>();
		
		hotel.addAll(List.of(
				
				cameraDoppia,
		        cameraTripla,
		        cameraDoppia1,
		        cameraTripla1,
		        cameraQuadrupla,
		        cameraQuadrupla1,
		        cameraDoppia2,
		        cameraTripla2
				
				));
		
		
//		int tot = 0;
//		for (Room room : hotel) {
//			tot+=room.getNumeroPostiLetto();
//			
//		}
//		System.out.println("Totale posti letto:" + tot);
//		
		
		System.out.println("Totale posti letto:" + calcolaNumeriPosti(hotel));
		calcolaNumeriPostiPerPiano(hotel);
		calcolaNumeroDoppie(hotel);
		searchDoubleRoomFl(hotel);
		searchDoubleSecFl(hotel);
		searchQuadRoomStFl(hotel);
		searchQuadRoomSecFl(hotel);
		
	}

}
