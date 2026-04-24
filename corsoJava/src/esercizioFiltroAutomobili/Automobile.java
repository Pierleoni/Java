package esercizioFiltroAutomobili;



public class Automobile {
	private String modello; 
	private String marca; 
	private String targa;
	
	public Automobile(String marca, String modello, String targa) {
		super();
		this.modello = modello;
		this.marca = marca;
		this.targa = targa;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModello() {
		return modello;
	}
	public void setModello(String modello) {
		this.modello = modello;
	}
	public String getTarga() {
		return targa;
	}
	public void setTarga(String targa) {
		this.targa = targa;
	}
	
	
	@Override
	public String toString() {
		return "Automobile :{ Marca : " + getMarca() + ", Modello : " + getModello() + ", Targa : "
				+ getTarga() + "}";
	} 
	
	

}
