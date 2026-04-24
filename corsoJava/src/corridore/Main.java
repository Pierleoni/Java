package corridore;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Corridore c1 = new Corridore();
		Thread tr = new Thread(c1, "Mario"); 
		tr.start();
		
		Corridore c2 = new Corridore(); 
		Thread tr2 = new Thread(c2, "Carla"); 
		tr2.start();
		
		Corridore c3 = new Corridore(); 
		Thread tr3 = new Thread(c3, "Salvo"); 
		tr3.start();
		
	}

}
