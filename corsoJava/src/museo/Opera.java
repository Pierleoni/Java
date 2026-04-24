package museo;

import java.util.Objects;

public abstract class Opera {
	private int id;
	private String titolo; 
	private String autore;
	private String statoOpera; 
	public Opera(int id, String titolo, String autore, String statoOpera) {
		
		this.setId(id);
		this.setTitolo(titolo);
		this.setAutore(autore);
		this.setStato(statoOpera);
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitolo() {
		return titolo;
	}
	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}
	public String getAutore() {
		return autore;
	}
	public void setAutore(String autore) {
		this.autore = autore;
	}
	
	public String getStato() {
		return statoOpera;
	}

	public void setStato(String stato) {
		switch (stato) {
			case "esposta" :
				this.statoOpera = stato;
				break;
			case "non esposta":
				this.statoOpera = stato;
				break;
			default: 
				this.statoOpera = "";
		}
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Opera other = (Opera) obj;
		return id == other.id;
	};
	
	
	

}
