package banca;

import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ContoCorrente {
	private String nome; 
	private String iban; 
	private LocalDate dataApertura; 
	private int saldoIniziale = 5000;
	public ContoCorrente(String nome, String iban, LocalDate dataApertura) {
		
		this.nome = nome;
		this.setIban(iban);
		this.dataApertura = dataApertura;
	}
	public String getNome() {
		return nome;
	}
	public String getIban() {
		return iban;
	}
	public LocalDate getDataApertura() {
		return dataApertura;
	}
	public int getSaldoIniziale() {
		return saldoIniziale;
	}
	public void setIban(String iban) {
		String ibanRegex = "^[A-Z]{2}[0-9]{2}[A-Z0-9]{11,30}$"; 
		Pattern pattern = Pattern.compile(ibanRegex); 
		Matcher matcher = pattern.matcher(ibanRegex); 
		if(matcher.find()) {
			
			this.iban = iban;
		}else {
			System.out.println("Match non trovato");
		}
	}
	
	
	
	
	
	@Override
	public String toString() {
		return "Nome : " + getNome() + ", Iban : " + getIban() + ", Data di apertura del conto corrente : "
				+ getDataApertura() + ", Saldo iniziale : " + getSaldoIniziale();
	} 
	
	
	
	

}
