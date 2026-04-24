package com.spring.staticheCalcolo.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.spring.staticheCalcolo.entity.TipoOperazione;
@Repository
public class DAOStaticheImpl implements DAOStatiche {

	Map<TipoOperazione, Integer> mappaStatistiche; 
	
	
	
	
	public DAOStaticheImpl(Map<TipoOperazione, Integer> mappaStatistiche) {
		this.mappaStatistiche = mappaStatistiche;
	}
	@Override
	public List<Integer> frequenzaUsoOperazioni() {
		// TODO Auto-generated method stub
		return new ArrayList<Integer>(mappaStatistiche.values());
	}

	@Override
	public int usoOperazione(TipoOperazione tipo) {
		int numeroOccorenza = mappaStatistiche.get(tipo); 
		if(numeroOccorenza <0) {
			throw new IllegalArgumentException("Errore! Il valore non è ammesso"); 
		}
		return numeroOccorenza;
	}

}
