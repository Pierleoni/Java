package oggetti;

import java.util.Date;

public class EsempioDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Istanzio un oggetto d:Date importata dalla librerie java.util
		Date d = new Date() ; 
		System.out.println(d); // se passiamo una refernce a print line; printline passa automaticamente un metodo di formattazione chiamato .toString()
		// possiamo fare la chiamata espilicta del .toString() oppure no
		// questo perché il printline chiama il .tostring() in automatico 
		d.setMonth(1); // il set non torna niente perché la modifica ricade sull'oggetto
		System.out.println(d); // cerca di mantenere tutti i valori che già aveva ma il 2 febbraio 2025 era domenica difatto ha cambiato il giorno
		//la classe Date preserva l'integrita dei suoi oggetti 
		d.setMonth(12); //non da errore; ma stampa gennaio del 2026
		//questo perche il tempo scorre sia in avanti che in dietro
		System.out.println(d);
		d.setMonth(-1);
		System.out.println(d);
		
		// creare una date a piacere
		Date natale = new Date(125, 11, 25); 
		System.out.println(natale); // torna tutta la struttura con i 9 pezzi 
		// non si può dedurre dal costruttore quanti parametri restiuisce 
		
	    
		
		
		
	}

}
