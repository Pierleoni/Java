package studioMedico;

public class Paziente extends Persona {
	private String email;

	public Paziente(String nome, String email) {
		super(nome);
		this.email = email;
	}

	
	@Override
	public String getNome() {
		// TODO Auto-generated method stub
		return super.getNome();
	}


	public String getEmail() {
		return email;
	}

	@Override
	public String toString() {
		return "Paziente :{Nome : " + super.getNome() +"Email : " + getEmail() +  "}";
	}
	
	
	
	
	
	

}
