package esercizioPatternAdapter;


// 1 metodo: dichiaro la classe 

public class AdapterPayment  extends PaymentSystem implements PaymentProcessor  {
	
	
	
	
	
	@Override
	public void pay(double amount) {
		double prodotto = amount*100; 
		makePayment((int) prodotto);
		
	}

}
