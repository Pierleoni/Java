package Classi;

public class Persona {
	
	// blocco dichiarativo degli attributi
	// per proteggere gli attributi devo abbassare la visibilità 
	// il private indica che l'attributo è privato
	// difatti nella workspace all'interno del file persona accanto a nome vedo un pallino rosso che indica che l'attributo è privato
	private String nome; 
	private int eta; 
	private double peso;
	// costruttore della classe
	// vado sul menu Source -> Generate Constructor using Fields
	public Persona(String nome, int eta, double peso) {
		
		this.nome = nome;
		this.eta = eta;
		this.peso = peso;
	} 
	
	public Persona(String nome, double peso) {
		
		this.nome = nome;
		// non dichiarando this.eta = 0 di default verra inzializzata cosi 
		this.peso = peso;
	}

	// per generare i getter e setter -> menu Source -> Generate Getters and Setter...
	// i metodi get ritorna la proprietà quindi pure il tipo è quello dell'attributo dichiarato
	public int getEta() {
		return eta;
	}

	// i metodi set non tornano niente perché la modifica ricade sull'oggetto
	// quando un metodo dichiara il vodi non c'è il return 
	public void setEta(int eta) {
		
		if (eta>=0) {
			
			this.eta = eta;
			
		}
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public String getNome() {
		return nome;
	}

	/*
	 C'è un metodo come __str__ in python che è un metodo di formatazzione per scrivere come stringa i ritorni dei metodi getter e setter
	 menu Source -> Generate toString()...
	 */
	@Override
	// non prende argomenti e torna una stringa di formattazione 
	// anche se gli attributi sono privati il metodo accede agli attributi anche se privati
	public String toString() {
		return "Persona [nome=" + nome + ", eta=" + eta + ", peso=" + peso + "]";
	} 
	// metodi operativi 
	public void cresce() {
		eta++; 
	}
	
	public void cresce (int incremento) {
		this.eta +=incremento; 
	}
	
	
	
}
