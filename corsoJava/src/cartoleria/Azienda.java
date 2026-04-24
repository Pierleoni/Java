package cartoleria;

public class Azienda extends Cliente {
	private double saldo; 

	public Azienda(String anagrafica, double saldo) {
		super(anagrafica);
		this.setSaldo(saldo);
	}


	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	@Override
	public void paga(double importo) {
//		devo aggiungere all'importo il 10% di commissione 
		double commissione = importo/10; 
		saldo = saldo - (importo+commissione); 
		
		
	}


	@Override
	public String toString() {
		return "Azienda :{" +super.toString() + ", saldo : " + saldo + "}";
	}
	
	

}
