package designPattern.factoryMethod;

public class FactoryProdotto {

	// qui imposto la logica creazionale
	@SuppressWarnings("deprecation")
	public static Prodotto getProdotto(String tipoProdotto) {
//		if(tipoProdotto.equals("Libro")) {
//			return new Libro("titolo del libro", 10, 15);
//		}else {
//			return new TShirt(10,25, "M");
//		}
		
		// JAVA REFLECTION 
		// -> tecnica che consente di creare un oggetto di una classe a partire dal nome della classe
		
		try {
			// 1 . carico la classe dalla stringa del nome
			Class classe = Class.forName(tipoProdotto);
			try {
				// 2. istanzio la classe  -> invoco il costruttore 0-args
				Prodotto ob = (Prodotto)classe.newInstance();
				System.out.println(ob.toString());
				return ob;
			} catch (InstantiationException | IllegalAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}
}
