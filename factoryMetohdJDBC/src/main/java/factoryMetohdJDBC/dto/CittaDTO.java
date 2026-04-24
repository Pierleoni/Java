package factoryMetohdJDBC.dto;

public class CittaDTO {
	private String nomeCitta; 
	private String regione;
	public CittaDTO(String nomeCitta, String regione) {
		
		this.setNomeCitta(nomeCitta);
		this.setRegione(regione);
	}
	public String getNomeCitta() {
		return nomeCitta;
	}
	public void setNomeCitta(String nomeCitta) {
		if(nomeCitta == null || nomeCitta.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Nome\" è vuoto."); 
		}
		this.nomeCitta = nomeCitta;
	}
	public String getRegione() {
		return regione;
	}
	public void setRegione(String regione) {
		if(regione == null || regione.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Regione\" è vuoto."); 
		}
		this.regione = regione;
	} 
	
	
	

}
