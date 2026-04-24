package mappe;

import java.util.Objects;

public class Studente {
	private String nome; 
	private int matricola; 
	private int annoImm;
	public Studente(String nome, int matricola, int annoImm) {
		
		this.nome = nome;
		this.matricola = matricola;
		this.annoImm = annoImm;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getMatricola() {
		return matricola;
	}
	public void setMatricola(int matricola) {
		this.matricola = matricola;
	}
	public int getAnnoImm() {
		return annoImm;
	}
	public void setAnnoImm(int annoImm) {
		this.annoImm = annoImm;
	}
	
	
	@Override
	public int hashCode() {
		return Objects.hash(matricola);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Studente other = (Studente) obj;
		return matricola == other.matricola;
	}
	@Override
	public String toString() {
		return "Studente :{ Nome : " + getNome() + ", Matricola : " + getMatricola() + ", anno di immatricolazione : "
				+ getAnnoImm() + "}";
	}
	
	
	
	
	

}
