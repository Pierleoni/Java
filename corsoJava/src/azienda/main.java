package azienda;

import java.util.Date;

public class main {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Numero di impiegati creati: " + Impiegato.getContatore());
		Impiegato imp = new Impiegato("Mirko", 1500, new Date());
		System.out.println("Numero di impiegati creati: " + Impiegato.getContatore());
		Impiegato imp2 = new Impiegato("Popa", 2_500, new Date());
		System.out.println("Numero di impiegati creati: " + Impiegato.getContatore());
		
		Impiegato imp3 = new Impiegato("Dioni", 1_800, new Date(120, 5,5)); 
		System.out.println("Numero di impiegati creati: " + Impiegato.getContatore());
		System.out.println("\n"+imp);
		System.out.println("\n"+imp2);
		System.out.println("\n"+imp3);
		
		System.out.println("\nAnno di assunzione di 'Mirko': "+imp.getAnnoAssunzione());
		System.out.println("\nAnno di assunzione di 'Dioni': "+imp3.getAnnoAssunzione());
		
		
		imp.incrSalario(100);
		System.out.println("\n"+imp.getSalario());
		imp3.incrSalario(20);
		System.out.println("\n"+imp3.getSalario());
		
		
		azienda azienda = new azienda("eng"); 
		azienda.assume(imp3);
		System.out.println(azienda);
		azienda.incrSalarioPerTutti(50);
		System.out.println(azienda);
		
		Manager m1 = new Manager("man1", 3_000, new Date(), "anna");
		@SuppressWarnings("deprecation")
		Manager m2 = new Manager("man2", new Date(115,1,1), "anna"); 
		System.out.println(m1);
		System.out.println(m2);
		
		m1.incrSalario(100);
		m2.incrSalario(100);
		System.out.println("Dopo aumento...");
		System.out.println(m1);
		System.out.println(m2);
		
		azienda.assume(m1);
		System.out.println(azienda);
		azienda.assume(m2);
		azienda.incrSalarioPerTutti(100);
		System.out.println(azienda);
		
	}

}
