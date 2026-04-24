package camerePrenotazioni;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Prenotazione p1 = new Prenotazione ("Mario Rossi", 22, 220);  
		Room r1 = new Room(101);
		
		System.out.println(r1.reserve("Mariella", 22, 220));
		System.out.println(r1.reserve("Carlo", 12, 221));
		System.out.println(r1.reserve("Carlotta", 5, 10));
		System.out.println(r1.reserve("Mario", 5, 10));
		System.out.println(r1.reservation());
	}

}
