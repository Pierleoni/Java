package operazioneProdotto;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


 

public class Test {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		ArrayList<Prodotto> catalogo = new ArrayList<Prodotto>();
		
		catalogo.add(new Prodotto(133, "latte", "alimentare", 100, true, 2.5, 0));
		catalogo.add(new Prodotto(134, "latte UHT", "alimentare", 0, false, 2.5, 0));
		catalogo.add(new Prodotto(113, "pomodori", "alimentare", 50, true, 1.5, 5));
		catalogo.add(new Prodotto(123, "libro", "media", 10, true, 10, 5));
		catalogo.add(new Prodotto(155, "maglietta", "abbigliamento", 20, true, 25, 10));
		catalogo.add(new Prodotto(184, "cd musicale", "media", 0, false, 12.5, 0));
		catalogo.add(new Prodotto(143, "smartphone", "elettronica", 80, true, 250, 10));
		catalogo.add(new Prodotto(144, "cuffie", "elettronica", 0, false, 250, 10));
		
		
		// 1. Ottenere i numeri delle categorie
		
		long numCategorie = 
				catalogo.stream()
				.map(p -> p.getCategoria() )
				.distinct()
				.count();
				
		System.out.println(numCategorie);
		
		
		// 2. Ottenere le categorie ordinate in ordine alfabetico
		// Dichiaro Lista di stringhe
		List<String> categorieOrdinate = 
				// inizio lo stream dei dati dall'ArrayList catalogo
				catalogo.stream()
				// mappo per ciascuno prodotto dell'ArrayList catalogo e restituisco un nuovo stream dove prendo la categoria di ciascun prodotto 
				.map(p->p.getCategoria())
				// evito la ripetizione di valori ripetuti
				.distinct()
				// ordino i nomi delle stringhe in senso ascendente
				.sorted()
				// stampo i valori mappati per testing
				.peek(e->System.out.println("Mapped value: " + e))
				.collect(Collectors.toList());
		
		System.out.println(categorieOrdinate);
		
		
		// 3. Ottenere i nomi dei prodotti ordinati per prezzo crescente
		
		
				
				catalogo.stream()
				.sorted((p1,p2)->Double.compare(p1.getPrezzo(),p2.getPrezzo()))
				.map(p->p.getDescrizione())
				.forEach(p->System.out.println(p));
		
				
		// 4. Ottenere i prodotti ordinati in base allo sconto
				// dichiaro Lista di prodotti
				List<Prodotto> prodottiOrdinatiPerSconto = 
						// avvio lo stream dall'ArrayList catalogo
						catalogo.stream()
						// ordino i prodotti in senso crescente in base allo sconto
						.sorted((p1, p2)->Integer.compare(p1.getSconto(),p2.getSconto()))
						// per ciascuno prodotto lo storo dentro una collection List
						.collect(Collectors.toList()); 
				
				// Stampo la collection
				System.out.println(prodottiOrdinatiPerSconto);
				
				// 5. Ottenere il prodotto con lo sconto maggiore
				
				Prodotto p = 
						catalogo.stream()
						.max((p1,p2)->Integer.compare(p1.getSconto(), p2.getSconto()))
						.get();
				
				System.out.println(p);
				
				
			// 6. Ottenere la somma dei prezzi dei prodotti alimentari
				
				
				
				
	}
	

}
