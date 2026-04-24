package traghetto;

public class Auto extends Veicolo {
	
	private String tipoVeicolo; 

	public Auto(String targa, int numPersone, String tipoVeicolo) {
		super(targa, numPersone);
		this.setTipoVeicolo(tipoVeicolo);
	}

	

	public String getTipoVeicolo() {
		return tipoVeicolo;
	}



	public void setTipoVeicolo(String tipoVeicolo) {
		if(tipoVeicolo.equals("mini")) {
			this.tipoVeicolo = tipoVeicolo;
		}else if(tipoVeicolo.equals("standard")) {
			this.tipoVeicolo = tipoVeicolo; 
		}else if(tipoVeicolo.equals("suv")) {
			this.tipoVeicolo = tipoVeicolo; 
		}else {
			System.out.println(); 
		}
		
	}


	@Override
	public double getTariffaBase() {
		if(tipoVeicolo.equals("mini") && !tipoVeicolo.equals(null)) {
			return 4; 
		}else if(tipoVeicolo.equals("standard") && !tipoVeicolo.equals(null)) {
			return 5; 
		}else if(tipoVeicolo.equals("suv") && !tipoVeicolo.equals(null)) {
			return 8.5; 
		}else {
			
			throw new IllegalStateException("Tipo veicolo non valido");
		}
	}
	
	@Override
	public int getMaxPersone() {
		
		return 5;
	}



	@Override
	public String toString() {
		return "Auto :{ tipoVeicolo : " + getTipoVeicolo() + ", tariffaBase() : " + getTariffaBase()
				+ ", getMaxPersone() : " + getMaxPersone() + "}";
	}



	

	


}
