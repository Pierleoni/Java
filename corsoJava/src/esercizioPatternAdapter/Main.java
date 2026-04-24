package esercizioPatternAdapter;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PaymentSystem pm = new PaymentSystem(); 
		
		pm.makePayment(100);
		
		AdapterPayment adptpy = new AdapterPayment(); 
		
		adptpy.pay(0.10);
		
		PaymentSystem pm2 = new PaymentSystem(); 
		
		AdapterPayment2 adtpy2 = new AdapterPayment2(pm2); 
		
		adtpy2.pay(0.10);

	}

}
