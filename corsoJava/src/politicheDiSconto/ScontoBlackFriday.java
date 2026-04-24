package politicheDiSconto;



// dichiaro classe contreta che implementa l'interfaccia Sconto 
public class ScontoBlackFriday implements Sconto {
	// Dichiaro attributo di tipo privato che è un oggetto di carello
//	private Carello carello; 
	
	
	// dichiaro costruttore della classe e inizializzo l'attributo 
//	public ScontoBlackFriday(Carello carello) {
//		super();
//		this.carello = carello;
//	}


	// overrido il metodo astratto di Sconto
	@Override
	public double calcolaSconto() {
		// Dichiaro variabile double in cui salvo la chiamata della funzione calcolaTotale di carello
//		double tot = carello.calcolaTotale(); 
		// dichiaro variabile double che rappresenta lo sconto del 20%
		double sconto = 0.20;
		return sconto; 
		// restituisco il risultato della moltiplicazione del risultato della chiamata di calcolaTotale * sconto - calcolaTotale
//		return tot - (tot*sconto); 
		}
		
		
		
		
	



//	@Override
//	public String toString() {
//		return "ScontoBlackFriday :{ carello : " + this.carello + "}";
//	}
	
	

}
