package com.spring.staticheCalcolo.dto;

import com.spring.staticheCalcolo.entity.TipoOperazione;

public class OperazioneMatematicheDTO {
	private int n1; 
	private int n2;
	private TipoOperazione tipo; 
	
	public OperazioneMatematicheDTO() {}

	
	
	
	public OperazioneMatematicheDTO(int n1, int n2, TipoOperazione tipo) {
		
		this.n1 = n1;
		this.n2 = n2;
		this.setTipo(tipo); 
	}




	public int getN1() {
		return n1;
	}

	public void setN1(int n1) {
		this.n1 = n1;
	}

	public int getN2() {
		return n2;
	}

	public void setN2(int n2) {
		this.n2 = n2;
	}




	public TipoOperazione getTipo() {
		return tipo;
	}




	public void setTipo(TipoOperazione tipo) {
		if(tipo.equals("")) {
			throw new IllegalArgumentException("Errore! Il campo \"Tipo\" è vuoto."); 
		}
		this.tipo = tipo;
	}




	
	
	
	
	
}
