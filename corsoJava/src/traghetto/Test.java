package traghetto;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Persona p = new Persona("Mario", "Rosssi"); 
		Tir t = new Tir("AB123ZX", 3 , 1.5); 
		System.out.println(t.getTarga());
		
		Moto m = new Moto("CD457EB", 1); 
		System.out.println(m.getTarga());
		
		Auto a = new Auto("AU789DZ", 5, "suv"); 
		System.out.println(a.getTarga());
		
		Biglietteria biglietteria = new Biglietteria(0.00); 
		
		biglietteria.aggiungiInCoda(p);
		biglietteria.aggiungiInCoda(t);
		biglietteria.aggiungiInCoda(m);
		biglietteria.aggiungiInCoda(a);
		System.out.println(biglietteria.riceviPagamento()); 
		System.out.println(biglietteria.getCassa());
		System.out.println(biglietteria.riceviPagamento());
		System.out.println(biglietteria.getCassa());
		System.out.println(biglietteria.riceviPagamento());
		System.out.println(biglietteria.getCassa());
		System.out.println(biglietteria.riceviPagamento());
		System.out.println(biglietteria.getCassa());
		

	}

}
