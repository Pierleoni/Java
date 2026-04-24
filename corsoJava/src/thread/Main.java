package thread;

public class Main {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		
		Counter c1 = new Counter("Thread1",20); 
		c1.start();
		//c1.start();
		Counter c2 = new Counter("Thread2", 20); 
		c2.start();
		
//		c1.run();
//		c2.run();
		
		
		CountDown cd = new CountDown("Countdown1", 50); 
		Thread tr = new Thread(cd, cd.getNome()); 
		tr.start();
		
		
		
//		try {
//			Thread.sleep(1000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		try {
			c1.join();
			c2.join();
			tr.join();
			// questa stampa avverrà dopo che c1, cs e tr hsnno finito il lavoro o sono morti
			System.out.println("fine lavoro del main");
		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		
		
		
	}

}
