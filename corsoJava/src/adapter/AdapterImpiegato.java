package adapter;

import java.time.LocalDate;


import azienda.Impiegato;

public class AdapterImpiegato implements Dipendente {
	
	private Impiegato imp; 
	// 1 soluzione: inizializzo il campo impiegato nel costruttore
	
	
	public AdapterImpiegato(Impiegato imp) {
		super();
		this.imp = imp;
	}
	
	
	
	
	public Impiegato getImp() {
		return imp;
	}




	public void setImp(Impiegato imp) {
		this.imp = imp;
	}



// ---------------- Esercizio adattamento--------------
	@Override
	public String getNomativo() {
		// TODO Auto-generated method stub
		return this.imp.getNome();
	}


	@Override
	public double getRetibuzioneAnnua() {
		// TODO Auto-generated method stub
		return this.imp.getSalario()*13;
	}

	@Override
	public int getAnniAnzianita() {
		// TODO Auto-generated method stub
		int annoAttuale = LocalDate.now().getYear(); 
		return annoAttuale - this.imp.getAnnoAssunzione();
	}




	@Override
	public String toString() {
		return "AdapterImpiegato :{ Impiegato : " + getImp() + ", Nominativo : " + getNomativo()
				+ ", Retibuzione annua : " + getRetibuzioneAnnua() + ", Anni di anzianita : " + getAnniAnzianita()
				+ " anni." +" }";
	}
}
