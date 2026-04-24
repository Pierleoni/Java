package thread;

public class CountDown implements Runnable {

	private int max; 
	private String nome; 
	
	
	public CountDown(String nome,int max) {
		super(); 
		this.nome = nome; 
		this.max = max;
	}


	@Override
	public void run() {
		for (int i = max; i >=1; i--) {
			if(i == max/2) {
				String s = null; 
				System.out.println(s.length());
			}
			System.out.println(Thread.currentThread().getName() + " - " + i);
		}
		
	}


	public String getNome() {
		return nome;
	}

	
}
