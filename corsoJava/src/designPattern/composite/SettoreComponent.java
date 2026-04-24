package designPattern.composite;



public abstract class SettoreComponent {
	

	
	private int id; 
	
	

	
	
	public SettoreComponent() {
		
	}


	public SettoreComponent(int id) {
		
		this.setId(id);
	}


	public int getId() {
		return id;
	}



	public void setId(int id) {
		if(id<=0) {
			throw new IllegalArgumentException("Errore! Il valore: " + id + "non è valido"); 
		}
		this.id = id;
	}
	public void add(SettoreComponent sc) throws LeafException {}; 
	
	
	public  boolean removeSettore(SettoreComponent sc) throws LeafException {
		return false; 
	};

	
	@Override
	public String toString() {
		return "SettoreComponent :{ id : " + id ;
	} 
	
	
	

}
