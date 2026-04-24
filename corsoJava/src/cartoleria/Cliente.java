package cartoleria;

public abstract class Cliente {
	private String anagrafica; 
	public Cliente(String anagrafica) {
		this.setAnagrafica(anagrafica); 
	}
	
	public String getAnagrafica() {
		return anagrafica; 
	}

	public void setAnagrafica(String anagrafica) {
		if(anagrafica !=null) {
			this.anagrafica = anagrafica;
		}
		
	}

	@Override
	public String toString() {
		return "anagrafica : " + anagrafica;
	}; 
	
	public abstract void paga(double importo); 
	
	
//	public static void main(String[] args) {
//		Cliente c = new Cliente("mario"); 
//		System.out.println(c);
//	}

}
