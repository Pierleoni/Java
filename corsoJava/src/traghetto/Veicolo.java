package traghetto;



public abstract class Veicolo implements Tariffabile {
	private String targa; 
	private int numPersone;
	
	public Veicolo(String targa, int numPersone) {
		
		
		this.setTarga(targa);
		this.setNumPersone(numPersone);
	}
	public String getTarga() {
		return targa;
	}
	public void setTarga(String targa) {
		if (targa != null && targa.matches("^[A-Z]{2}[0-9]{3}[A-Z]{2}$")) {
		    this.targa = targa;
		} else {
		    throw new IllegalArgumentException("Targa non valida");
		}
	}
	public int getNumPersone() {
		return numPersone;
	}
	public void setNumPersone(int numPersone) {
		// Controllo: se il numero delle persone è maggiore o uguale a 1 
		//e il numero delle persone è minore o uguale all'invocazione del metdo getMaxPersone()
		if (numPersone >= 1 && numPersone <= getMaxPersone()) {
			// inizializzo il campo
	        this.numPersone = numPersone;
	    } else {
	    	// altrimenti inalzo un'eccezzione 
	        throw new IllegalArgumentException("Numero persone non valido");
	    }
	}
	
	public abstract double getTariffaBase(); 
	
	// siccome il numero massimo dei passeggeri varia per ogni sottoclasse di veicolo; implemento metodo astratto che ritorna un numero intero 
	// questo metodo serve per settare il numero massimo dei passegeri(conducente compreso) per ciascun tipo di veicolo
	public abstract int getMaxPersone();
	@Override
	public double calcolaTariffa() {
		// TODO Auto-generated method stub
		double totTariffa = getTariffaBase() + (getNumPersone() * 2.5);
		return totTariffa; 
		
	} 
	
	
	
	
	
	
	
	
}
