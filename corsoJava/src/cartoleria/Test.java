package cartoleria;

public class Test {

	public static void main(String[] args) {
		Privato p = new Privato("mario", 200); 
		p.paga(10); 
		System.out.println(p);
		
		Azienda a = new Azienda("its", 1000); 
		a.paga(100);
		System.out.println(a);
		
		Gomme g = new Gomme("Giotto", 1.50, 4.50,"430" ,"4*5.20*2" , "rettangolare"); 
		
		Penna penna = new Penna("Faber", "Lami2000", 22.50, 50, "blue");
		System.out.println(g);
		System.out.println(penna);
		
		Cartoleria cartoleria = new Cartoleria(); 
		cartoleria.addProdotto(penna);
		cartoleria.addProdotto(g);
		cartoleria.costoTotale(); 
		cartoleria.ricaviTotali(); 
		System.out.println(cartoleria);
		

	}

}
