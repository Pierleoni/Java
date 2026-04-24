package casettoTutorial;

public class Genitore extends Thread{
	
	private Cassetto cassetto;
	private int mesi;
	private int numFigli;
	
	public Genitore(Cassetto cassetto,int mesi,int numFigli, String nome){
		super(nome);
		this.cassetto=cassetto;
		this.mesi = mesi;
		this.numFigli = numFigli;
	}		
	
	public void run()
	{
		for(int i=0;i<mesi*numFigli;i++)
		{
			int paghetta=(int)(10*Math.random()+1);
			cassetto.caricaPaghetta(paghetta);
			System.out.println(Thread.currentThread().getName() +" ha inserito: "+paghetta);
			
			try
			{
				Thread.sleep((long)(2000*Math.random()));
			}	
			catch(InterruptedException e)
			{	
				System.out.println("Errore "+e.getMessage());		
			}
		}
		System.out.println("fine attivita' del genitore:"+Thread.currentThread().getName());
	}	
}
