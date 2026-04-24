package studioMedico;

import java.time.LocalDate;

import java.util.LinkedList;

public class GestoreAmbulatorio {
	
	private LinkedList<Medico> medicoLista; 
	private LinkedList<Appuntamento> listaAppuntamento; 
	
	
	public GestoreAmbulatorio() {
		this.medicoLista = new LinkedList<Medico>();
		this.listaAppuntamento = new LinkedList<Appuntamento>();
		
	}


	public LinkedList<Medico> getMedicoLista() {
		return medicoLista;
	}


	public LinkedList<Appuntamento> getListaAppuntamento() {
		return listaAppuntamento;
	}
	
	public boolean aggiungiMedico(Medico medico) throws IstanzaGiàPresente, NullPointerException {
		if (medicoLista.contains(medico)) {
			throw new IstanzaGiàPresente();
			
		}else if (medico.getNome().equals("") && medico.getSpecializzazione().equals("")) {
			throw new NullPointerException("Errore! il nome e la specializzazione non devono essere vuoti");
		}
		medicoLista.add(medico);
		return true;
		
		
		
	}
	
	
	public void prenotaAppuntamento(Medico nomeMedico, Paziente paziente, LocalDate data, String ora) throws CollisionEqualsException,ArrayNotObject,NullPointerException,IstanzaGiàPresente {
		
		if (!(medicoLista.contains(nomeMedico))) {
			throw new ArrayNotObject();
		};
		for (Appuntamento appuntamento : listaAppuntamento) {
			if (nomeMedico.getNome().equals("") && paziente.getEmail().equals("")) {
				throw new NullPointerException("Errore! Devono essere indicati il nome del medico e l'email del paziente");
			}
			if(appuntamento.getMedico().equals(nomeMedico) && data.equals(appuntamento.getData()) && ora.equals(appuntamento.getOra())) {
				throw new CollisionEqualsException();
			}
			if (appuntamento.getPaziente().equals(paziente) && data.equals(appuntamento.getData()) && ora.equals(appuntamento.getOra())) {
				throw new CollisionEqualsException();
			}
			
			
			
		}
		Appuntamento a = new Appuntamento(nomeMedico,paziente, data, ora );
		listaAppuntamento.add(a);
	}

}
