package bankAccount;

import java.time.Instant;
import java.util.ArrayList;

public class Banca {
	private String nome; 
	private double capitale; 
	private ArrayList<BankAccount> conti;
	public Banca(String nome, double capitale) {
		super();
		this.nome = nome;
		this.capitale = capitale;
		this.conti = new ArrayList<BankAccount>();
	}
	public String getNome() {
		return nome;
	}
	public double getCapitale() {
		return capitale;
	}
	public ArrayList<BankAccount> getConti() {
		return conti;
	} 
	
	public void open(BankAccount bka) {
		if(conti.contains(bka) ) {
			System.out.println("Il conto è già presente");
		}else {
			conti.add(bka);
		}
	}
	
	public void close(BankAccount bka) {
		if (conti.contains(bka)) {
			conti.remove(bka); 
		}else {
			System.out.println("Il conto non è presente nella lista");
		}
	}
	
	public void trasferimento(BankAccount ordinante, BankAccount beneficiario, double quantita, Instant data ) {
		if(quantita<=0) {
			System.out.println("La quantità deve essere maggiore di 0");
		}else if(conti.contains(ordinante) && conti.contains(beneficiario)) {
			ordinante.gestioneMovimento(new Movimento(data,Operazione.Prelievo, quantita));
			beneficiario.gestioneMovimento(new Movimento(data, Operazione.Versamento, quantita));
			System.out.println("Operazione avvenuta con successo");
		}else {
			System.out.println("Errore!");
		}
	}
	
	public double patrimonio() {
		double somma = capitale; 
		for (BankAccount bankAccount : conti) {
			somma+=bankAccount.getSaldo();
		}
		return somma; 
	}
	@Override
	public String toString() {
		return "Banca :{ nome : " + nome + ", capitale : " + capitale + ", conti : " + conti + ", patrimonio() : "
				+ patrimonio() + "}";
	}
	
	
}
