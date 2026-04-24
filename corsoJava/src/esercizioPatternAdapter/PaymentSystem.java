package esercizioPatternAdapter;


// dichiaro la classe PaymentSystem
public class PaymentSystem {
	// dichiaro metodo pubblico che non ritorna nulla 
	// accetta come parametro in input l' ammontare in centesimi
	public void makePayment(int amountInCents) {
		// stampo questo messaggio
		System.out.println("Pagamento effettuato: " + amountInCents +" centesimi"); 
	}

	
}
