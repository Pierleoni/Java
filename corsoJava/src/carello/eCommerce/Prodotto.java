package carello.eCommerce;

import java.util.Objects;

public class Prodotto {
		private int id; 
		private String descrizione; 
		private int quantita; 
		private double prezzo;
		public Prodotto(int id, String descrizione, int quantita, double prezzo) {
			
			this.setId(id);
			this.setDescrizione(descrizione);
			this.setQuantita(quantita);
			this.setPrezzo(prezzo);
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			if(id>-1) {
				this.id = id;
			}else {
				throw new IllegalArgumentException("Valore inserito non valido");
				
			}
			
		}
		public String getDescrizione() {
			
			
			return descrizione;
		}
		public void setDescrizione(String descrizione) {
			if(descrizione.equals("")) {
				throw new NullPointerException("La descrizione non può essere una stringa vuota");
			}else {
				this.descrizione = descrizione;
				
			}
		}
		public int getQuantita() {
			return quantita;
		}
		public void setQuantita(int quantita) {
			if(quantita >0) {
				this.quantita = quantita;
				
			}else {
				throw new IllegalArgumentException("Valore inserito non valido"); 
			}
		}
		public double getPrezzo() {
			return prezzo;
		}
		public void setPrezzo(double prezzo) {
			if(prezzo>0.0) {
				
				this.prezzo = prezzo;
			}else {
				throw new IllegalArgumentException("Valore inserito non valido");
			}
		}
		
		
		
		
		@Override
		public int hashCode() {
			return Objects.hash(id);
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Prodotto other = (Prodotto) obj;
			return id == other.id;
		}
		@Override
		public String toString() {
			return "Prodotto :{ getId() : " + getId() + ", getDescrizione() : " + getDescrizione()
					+ ", getQuantita() : " + getQuantita() + ", getPrezzo() : " + getPrezzo() + "}";
		} 
		
		
		
}
