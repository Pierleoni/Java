package casettoTutorial;

public class Figlio extends Thread{
	
	private Cassetto cassetto;
	private int mesi;
	
	public Figlio(Cassetto cassetto,int mesi,String nome){
		super(nome);
		this.cassetto=cassetto;
		this.mesi = mesi;
	}	
	
	public void run()
	{
		for(int i=0;i<mesi;i++)
		{
			System.out.println(Thread.currentThread().getName() 
					+" ha preso : "+cassetto.ottieniPaghetta()+" dal cassetto");

			try
			{
				Thread.sleep((long)(2000*Math.random()));
			}	
			catch(InterruptedException e)
			{	
				System.out.println("Errore "+e.getMessage());	
			}	
		}
		
		System.out.println("fine attivita' del figlio:"+Thread.currentThread().getName());
	}	
}
