package bankAccount;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class BankAccount {
	private String intestatario; 
	private int numero; 
	private double saldo;
	private ArrayList<Movimento> listaMovimenti;
	private double saldoIniziale; 
	
//	Costruttore con saldo positivo
	public BankAccount(String intestatario, int numero, double saldoIniziale) {
		
		this.intestatario = intestatario;
		this.numero = numero;
		this.saldo = 0;
		this.listaMovimenti = new ArrayList<Movimento>();
		this.gestioneMovimento(new Movimento(Instant.now(), Operazione.Versamento, saldoIniziale ));
		
	}
	// costruttore con saldo nullo
	public BankAccount(String intestatario, int numero) {
		
		this.intestatario = intestatario;
		this.numero = numero;
		this.saldo = 0;
		this.listaMovimenti = new ArrayList<Movimento>();
		this.saldoIniziale = this.saldo; 
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		if(saldo>0) {
			
			this.saldo = saldo;
		}
		else {
			this.saldo = 0; 
		}
	}
	public String getIntestatario() {
		return intestatario;
	}
	public int getNumero() {
		return numero;
	}
	public ArrayList<Movimento> getListaMovimenti() {
		return listaMovimenti;
	} 
	
	
	public void gestioneMovimento(Movimento movimento) {

		if(movimento.getOperazione()==Operazione.Prelievo && movimento.getImporto()<=this.saldo) {
			this.setSaldo(this.saldo - movimento.getImporto());
			listaMovimenti.add(movimento);
			
		}else if(movimento.getOperazione()==Operazione.Versamento) {
			this.setSaldo(this.saldo+movimento.getImporto());
			listaMovimenti.add(movimento);
		};
	}
	@Override
	public String toString() {
		return "BankAccount :{ intestatario : " + intestatario + ", numero : " + numero + ", saldo : " + saldo
				+ ", listaMovimenti : " + listaMovimenti + "}";
	};
	
	// questo metodo fa la somma algebrica dei movimenti sul conto 
	public boolean checkBalance() {
		// Per ogni movimento nella lista 
		//double somma = 0; 
		double prelievi = 0; 
		double versamenti = 0; 
		for (Movimento movimento : listaMovimenti) {
			
			
			if(movimento.getOperazione()==Operazione.Prelievo) {
				prelievi-=movimento.getImporto();
			}else {
				versamenti+=movimento.getImporto();
			}
		}
		if (saldo==versamenti+prelievi) {
			return true; 
		}else {
			return false;
		}
//		somma = saldoIniziale + (prelievi-versamenti); 
//		return somma == this.saldo; 
	}; 
	
	public ArrayList<Movimento> getMovimento() {
		return listaMovimenti;  
	}
	
	

}
