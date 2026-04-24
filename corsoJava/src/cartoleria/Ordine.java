package cartoleria;

import java.time.LocalDate;
import java.util.ArrayList;

public class Ordine {
	// attributo di classe statico condiviso da tutti gli attributi della classe
	// serve per implementare la progressione di numeroConto 
	// non va implementato nell costruttore 
	// se la fai partire da 1 
	private static int contaNumeri = 1; 
	private int numeroConto; 
	private LocalDate data; 
	private Cliente cliente; 
	// la new si poteva di scrivere anche nel costruttore, esattamente come in Python 
	private ArrayList<Prodotto> merci = new ArrayList<>();
	
	private boolean pagato;
	
	public Ordine(LocalDate data, Cliente cliente) {
		
		this.setData(data);
		this.setCliente(cliente);
		this.numeroConto = contaNumeri; 
		contaNumeri++; 
		this.pagato = false; 
	}

	

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public int getNumeroConto() {
		return numeroConto;
	}

	public void setNumeroConto(int numeroConto) {
		this.numeroConto = numeroConto;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public ArrayList<Prodotto> getMerci() {
		return merci;
	}

	public void setMerci(ArrayList<Prodotto> merci) {
		this.merci = merci;
	}

	public static int getContaNumeri() {
		return contaNumeri;
	} 
	
	public boolean isPagato() {
		return pagato;
	}
	
	public double calcolaTotale() {
		double totale = 0; 
		for (Prodotto prodotto : merci) {
			totale += prodotto.getPrezzoVendita();
			
		}; 
		return totale; 
	}
	
	public void chiudi() {
		if(!pagato) {
			double totale = this.calcolaTotale(); 
			this.cliente.paga(totale); //chiamata polimorfica 
			pagato = true; 
		}
		
		
	}
	@Override
	public String toString() {
		return "Ordine :{ numeroConto : " + numeroConto + ", data : " + data + ", cliente : " + cliente + ", merci : "
				+ merci + "}";
	}



	
	

}
