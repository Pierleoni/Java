package studioMedico;

public class Medico extends Persona {
	private String specializzazione;

	public Medico(String nome, String specializzazione) {
		super(nome);
		this.specializzazione = specializzazione;
	}

	
	
	@Override
	public String getNome() {
		
		return super.getNome();
	}



	public String getSpecializzazione() {
		return specializzazione;
	}

	@Override
	public String toString() {
		return "Medico :{Nome : " + super.getNome() + "Specializzazione : " + getSpecializzazione() +  "}";
	}

	

	
	

}
