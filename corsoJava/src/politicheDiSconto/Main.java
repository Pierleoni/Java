package politicheDiSconto;



public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Prodotto mouse = new Prodotto("mouse", 1, 22.50); 
		
		Prodotto matita = new Prodotto("matita", 3, 12.30);
		
		Prodotto screen = new Prodotto("tablet", 1, 150.00);
		
		Prodotto tel = new Prodotto("Telefono", 2, 650.50); 
		
		Sconto sc = new ScontoBlackFriday(); 
		Sconto sc2 = new ScontoSaldiEstivi(); 
		Sconto sc3 = new ScontoSaldiInvernali(); 
		
		
		Carello carello = new Carello(sc); 
		
		System.out.println(carello.addProdotto(mouse));
		System.out.println(carello.addProdotto(matita));
		System.out.println(carello.addProdotto(screen));
		System.out.println(carello.addProdotto(tel));
		
		 
		for (Prodotto p: carello.getListaProdotti()) {
			System.out.println(p);
		}
		
		System.out.println("Calcolo dei prezzi + sconto Black Friday: " + carello.calcolaTotale());
		System.out.println();
		
		Carello c2 = new Carello(sc2); 
		for (Prodotto p:c2.getListaProdotti()) {
			System.out.println(p);
			}
		System.out.println(c2.addProdotto(mouse));
		System.out.println(c2.addProdotto(matita));
		System.out.println(c2.addProdotto(screen));
		System.out.println(c2.addProdotto(tel));
		System.out.println("Calcolo dei prezzi + sconto dei saldi estivi: " + c2.calcolaTotale());
		
		System.out.println();
		Carello c3 = new Carello(sc3); 
		for (Prodotto p:c3.getListaProdotti()) {
			System.out.println(p);
			}
		System.out.println(c3.addProdotto(mouse));
		System.out.println(c3.addProdotto(matita));
		System.out.println(c3.addProdotto(screen));
		System.out.println(c3.addProdotto(tel));
		System.out.println("Calcolo dei prezzi + sconto dei saldi invernali: " + c3.calcolaTotale());
		
		
	}
	
	
}
