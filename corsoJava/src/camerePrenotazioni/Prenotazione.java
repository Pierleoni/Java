package camerePrenotazioni;



public class Prenotazione implements Comparable<Prenotazione> {
	private String nome; 
	private int dataInizio; 
	private int dataFine;
	public Prenotazione(String nome, int dataInizio, int dataFine) {
		
		this.nome = nome; 
		this.setDataInizio(dataInizio);
		this.setDataFine(dataFine);
	}
	public int getDataInizio() {
		return dataInizio;
	}
	public void setDataInizio(int dataInizio) {
		if(dataInizio >= 1 && dataInizio<=365) {
			
			this.dataInizio = dataInizio;
		}else {
			System.err.println("Errore!");
		}
	}
	public int getDataFine() {
		return dataFine;
	}
	public void setDataFine(int dataFine) {
		if(dataFine>=1 && dataFine<=365) {
			
			this.dataFine = dataFine;
		};
	}
	public String getNome() {
		return nome;
	}
	@Override
	public String toString() {
		return "Prenotazione :{ Data di check-in: " + getDataInizio() + ", Data di check-out : " + getDataFine()
				+ ", nome cliente : " + getNome() + "}";
	}
	@Override
	public int compareTo(Prenotazione o) {
		if(this.getDataInizio()>o.getDataInizio()) {
			return 1;
		}else if(this.dataInizio<o.getDataInizio()) {
			return -1;
		}else {
			
			return 0;
		}
		
	}; 
	
	
	
	

}
