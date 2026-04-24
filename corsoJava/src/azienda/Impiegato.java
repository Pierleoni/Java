package azienda;

import java.text.DateFormat;

import java.util.Date;

import java.util.Objects;

public class Impiegato implements Comparable<Impiegato> {
	private final String nome; 
	private double salario; 
	private final Date dataAssunzione; 
	
//	La variabile statica non viene considerata nella wizard di SOurce → generate construnctor using fileds..
	
	
	private static int contatore = 0;

	public Impiegato(String nome, double salario, Date dataAssunzione) {
		this.nome = nome;
		this.salario = salario;
		this.dataAssunzione = dataAssunzione;
		contatore++; 
	}

	public String getNome() {
		return nome;
	}

	public double getSalario() {
		return salario;
	}

	public Date getDataAssunzione() {
		return dataAssunzione;
	}

	public static int getContatore() {
		return contatore;
	} 
	
	public void setSalario(double salario) {
		this.salario = salario;
	}

	@SuppressWarnings("deprecation")
	public int getAnnoAssunzione() {
		return this.dataAssunzione.getYear() + 1900; 
	}
	
	public void incrSalario(double aumento) {
		this.salario += aumento; 
		
	}

	@Override
	public String toString() {
		DateFormat df = DateFormat.getDateInstance(DateFormat.FULL);
		String dFormattata = df.format(dataAssunzione); 
		return "Nome Dipendente = " + nome + ", salario = " + salario + ", dataAssunzione = " + dFormattata;
	}
	
	
	public int compareTo(Impiegato p) {
		return this.getNome().compareTo(p.getNome());
	}

	@Override
	public int hashCode() {
		return Objects.hash(dataAssunzione, nome, salario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		Impiegato other = (Impiegato) obj;
		return Objects.equals(dataAssunzione, other.dataAssunzione) && Objects.equals(nome, other.nome)
				&& Double.doubleToLongBits(salario) == Double.doubleToLongBits(other.salario);
	}

	
	
	
	
	
}
