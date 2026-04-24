package esercizioPatternAdapter;
// 2 metodo: 
// dichiaro una classe AdapterPayment2 che implementa l' interfaccia PaymentProcessor 
public class AdapterPayment2 implements PaymentProcessor {
// dichiaro attirbuto privato come oggetto di PaymentSystem 
	private PaymentSystem p;
	
	// dichiaro il costruttore e inizializzo l'attributo 
	public AdapterPayment2(PaymentSystem p) {
		super();
		this.p = p;
	}

// overrido il metodo dell'interfaccia
	@Override
	public void pay(double amount) {
		// dichiaro variabile double e salvo il prodotto della moltiplicazione tra il parametro di input * 100
		
		double prodotto = amount*100; 
		// invoco la funzione di PaymentSystem e come arogmento della chiamata casto in int la variabile prodotto
		p.makePayment((int) prodotto);
	}

}
