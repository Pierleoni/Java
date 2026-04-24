package adapter;

import java.util.Date;


import azienda.Impiegato;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		@SuppressWarnings("deprecation")
		Impiegato imp = new Impiegato("Mario", 1200.00, new Date(100,1,1));
		
		System.out.println(imp);
		AdapterImpiegato adptImp = new AdapterImpiegato(imp); 
		System.out.println(adptImp);
		System.out.println(adptImp.getAnniAnzianita());
		System.out.println(adptImp.getNomativo());
		System.out.println(adptImp.getRetibuzioneAnnua());
		
	}

}
