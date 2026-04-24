package com.spring.staticheCalcolo.dao;

import java.util.List;

import com.spring.staticheCalcolo.entity.TipoOperazione;

public interface DAOStatiche {
	public List<Integer> frequenzaUsoOperazioni(); 
	public int usoOperazione(TipoOperazione tipo); 

}
