package operazioneProdotto;



public class Prodotto {
	private int codiceNumerico; 
	private String descrizione;
	private String categoria; 
	private int quantita; 
	private boolean disponibilita; 
	private double prezzo; 
	private int sconto;
	public Prodotto(int codiceNumerico, String descrizione, String categoria, int quantita, boolean disponibilita,
			double prezzo, int sconto) throws Exception {
		
		this.codiceNumerico = codiceNumerico;
		this.setDescrizione(descrizione);
		this.setCategoria(categoria);
		this.setQuantita(quantita);
		this.disponibilita = disponibilita;
		this.setPrezzo(prezzo);
		this.sconto = sconto;
	}
	public int getCodiceNumerico() {
		return codiceNumerico;
	}
	public void setCodiceNumerico(int codiceNumerico) {
		
		this.codiceNumerico = codiceNumerico;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) throws Exception {
		if(descrizione.equals("")) {
			throw new Exception("Errore!La descrizione non può essere vuota");
		}else {
			
			this.descrizione = descrizione;
		}
		
	}
	public int getQuantita() {
		return quantita;
	}
	public void setQuantita(int quantita) {
		this.quantita = quantita;
		
	}
	public double getPrezzo() {
		return prezzo;
	}
	public void setPrezzo(double prezzo) {
		if (prezzo<=0) {
			throw new RuntimeException("Errore!Inserire un valore maggiore o uguale a 1"); 
		}
		this.prezzo = prezzo;
	}
	public int getSconto() {
		return sconto;
	}
	public void setSconto(int sconto) {
		this.sconto = sconto;
	}
	public String getCategoria() {
		
		return categoria;
	}
	
	
	public void setCategoria(String categoria) {
		switch (categoria) {
		case "alimentare": 
			this.categoria = categoria;
			break; 
		case "media": 
			this.categoria = categoria; 
			break; 
		
		case "abbigliamento": 
			this.categoria = categoria; 
			break; 
		case "elettronica":
			this.categoria = categoria; 
			break; 
		default: 
			this.categoria = ""; 
		
		} 
	}
	public boolean isDisponibilita() {
		
		return disponibilita;
	}
	@Override
	public String toString() {
		return "Prodotto :{ codice numerico : " + getCodiceNumerico() + ", descrizione : " + getDescrizione()
				+ ", quantita : " + getQuantita() + ", prezzo() : " + getPrezzo() + ", sconto() : "
				+ getSconto() + ", categoria : " + getCategoria() + ", disponibilita : " + isDisponibilita()
				+ "}";
	} 
	
	
	
	

	
	
}
