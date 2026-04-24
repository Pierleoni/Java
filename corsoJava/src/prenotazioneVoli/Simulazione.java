package prenotazioneVoli;

public class Simulazione {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Assegnatore ass =  new Assegnatore(); 
		Cliente c1 = new Cliente("Carlo", 10, ass); 
		Cliente c2 = new Cliente("Carla", 5, ass);
		
		Cliente c3 = new Cliente("Dario", 3, ass); 
		Cliente c4 = new Cliente("Matteo", 4, ass); 
		
		
		c1.start();
		c2.start();
		c3.start();
		c4.start();
	}

}
