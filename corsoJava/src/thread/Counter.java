package thread;

public class Counter extends Thread {

	private int max; 
	public Counter (int max) {
		super(); 
		this.max = max; 
	}
	
	
	public Counter(String nome,int max) {
		super(nome);
		this.max = max;
	}


	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 1; i<=max; i++) {
			try {
				Thread.sleep((int)Math.random()*10);
				System.out.println("Riposa");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName() + " - " + i);
		}
		
	}
	
	
}
