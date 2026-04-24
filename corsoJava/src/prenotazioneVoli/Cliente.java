package prenotazioneVoli;

public class Cliente extends Thread{
	
	private int numPosti; 
	private Assegnatore assegnatore;
	public Cliente( String nome,int numPosti, Assegnatore assegnatore) {
		super(nome);
		
		this.setNumPosti(numPosti);
		this.assegnatore = assegnatore;
	}
	
	
	public int getNumPosti() {
		return numPosti;
	}
	public void setNumPosti(int numPosti) {
		if (numPosti<=0) {
			throw new RuntimeException(); 
		}
		this.numPosti = numPosti;
	}
	public Assegnatore getAssegnatore() {
		return assegnatore;
	}


	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + " sta prenotando " + getNumPosti());
	
		try {
			this.assegnatore.assegnaPosti(Thread.currentThread().getName(), numPosti);
		} catch (PostiNonDispException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	} 
	

	
}
