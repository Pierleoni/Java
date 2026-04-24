package rubrica;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Contatto c1 = new Contatto("Mario", "Rossi", "3490985860");
		Contatto c2 = new Contatto("Dario", "Ravenna", "5678590342"); 
		Contatto c3 = new Contatto("Mario", "Rossi", "1289204789"); 
		System.out.println(c1.getNome());
		System.out.println(c1.getCognome());
		System.out.println(c1.toString());
		
		Rubrica r1 = new Rubrica(); 
		System.out.println(r1);
		r1.addContatto(c1);
		r1.addContatto(c2);
		r1.addContatto(c3);
		if(r1.showContact(1) != null)
			System.out.println(r1.showContact(1));
		else
			System.out.println("errore");
		
	}

}
