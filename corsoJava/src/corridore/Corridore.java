package corridore;

import java.util.Random;

public class Corridore implements Runnable {
	Random r  = new Random(); 
	static int p = 1; 
	
	
	




	@Override
	public void run() {
		for(int i = 1; i<=6; i++) {
			try {
				
				Thread.sleep((int) r.nextInt(200, 801));
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName() + " ha completato la tappa " + i);
		}
		
		System.out.println(Thread.currentThread().getName() + " è arrivato in posizione " + p);
		p += 1; 
		
	}

	
}
