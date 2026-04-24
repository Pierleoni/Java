package casettoTutorial;
// dichiaro classe Cassetto
public class Cassetto {
	// dichiaro gli attributi 
	private int paghetta;
	private boolean disponibile; 
	
	// dichiaro costruttore dove inizializzo gli attributo con valori di defualt
	public Cassetto()
	{
		paghetta=0;
		disponibile=false;
	
	}	
	
	public synchronized int ottieniPaghetta()
	{
		while(!disponibile)
		{
			try
			{
				System.out.println("cassetto bloccato, "+Thread.currentThread().getName()
						+" ha tentato di aprire \n"+Thread.currentThread().getName()
						+" deve aspettare!!!!!");
				this.wait();	 // rilascio del lock sull'oggetto this (cioè il cassetto)			
			}catch(InterruptedException e){}
		}

		// prelevamento paghetta
		
		int val= paghetta;
		paghetta=0;
		disponibile = false;
		System.out.println("cassetto sbloccato da "+Thread.currentThread().getName());
		// notifica per tutti gli altri thread in attesa sul cassetto
		this.notifyAll();
		return val;
	}
	public synchronized void caricaPaghetta(int v)
	{
		
		while(disponibile)
		{
			try 
			{
				System.out.println("cassetto bloccato,la paghetta deve essere ancora ritirata \n"+Thread.currentThread().getName()+" deve aspettare!!!!!");
				this.wait();				
			}catch(InterruptedException e){}
		}
		// caricamento paghetta
		paghetta=v;
		disponibile = true;
		
		// notifica per tutti gli altri thread
		this.notifyAll();	
		System.out.println("cassetto sbloccato da "+Thread.currentThread().getName());	
	}

}
