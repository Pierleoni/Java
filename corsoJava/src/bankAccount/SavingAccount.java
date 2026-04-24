package bankAccount;

import java.time.Instant;
import java.time.LocalDate;

public class SavingAccount extends BankAccount {
	private double interesse;
	private int numeroPrelievi;

	public SavingAccount(String intestatario, int numero, double saldoIniziale, double interesse, int numeroPrelievi) {
		super(intestatario, numero, saldoIniziale);
		// TODO Auto-generated constructor stub
		this.setInteresse(interesse);
		this.setNumeroPrelievi(numeroPrelievi);

	}

	public SavingAccount(String intestatario, int numero, double interesse, int numeroPrelievo) {
		super(intestatario, numero);
		// TODO Auto-generated constructor stub
		this.setInteresse(interesse);
		this.setNumeroPrelievi(numeroPrelievo);

	}

	public double getInteresse() {
		return interesse;
	}

	public void setInteresse(double interesse) {
		if (interesse > 0) {

			this.interesse = interesse;
		} else {
			this.interesse = 0;
		}
	}

	public int getNumeroPrelievi() {
		return numeroPrelievi;
	}

	public void setNumeroPrelievi(int numeroPrelievi) {
		if (numeroPrelievi > 0) {

			this.numeroPrelievi = numeroPrelievi;
		} else {
			this.numeroPrelievi = 0;
		}
	}

	@Override
	public void gestioneMovimento(Movimento movimento) {
		// TODO Auto-generated method stub
		if(movimento.getOperazione()==Operazione.Versamento) {
			
			super.gestioneMovimento(movimento);
		}else {
			int contaPrelievi = 0; 
			for (Movimento m : getListaMovimenti()) {
				if(m.getOperazione()==Operazione.Prelievo && m.getData()==Instant.now()) {
					contaPrelievi++; 
				}
			}
			if (contaPrelievi<numeroPrelievi) {
				super.gestioneMovimento(movimento);
				 
			}
			
	}
		}
	public double calcolaInteresse() {
		double result = (this.getSaldo()*this.getInteresse()*365)/36500;
		return result; 
		
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString() + "\nSavingAccount :{ interesse : " + interesse + ", numeroPrelievi : " + numeroPrelievi
				+ ", calcolaInteresse() : " + calcolaInteresse() + "}";
	}

	
	

}
