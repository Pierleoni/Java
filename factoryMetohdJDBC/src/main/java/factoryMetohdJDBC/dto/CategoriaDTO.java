package factoryMetohdJDBC.dto;

public class CategoriaDTO {
	private int id; 
	private String description;
	public CategoriaDTO(int id, String description) {
		
		this.setId(id);
		this.setDescription(description);
	}
	public CategoriaDTO(String description) {
		
		this.description = description;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		if(id <0 ) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + id + " non è valido"); 
		}
		this.id = id;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		if(description == null || description.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Descrizione\" è vuoto. "); 
		}
		this.description = description;
	}
	
	
	
	
	
	
	
	

}
