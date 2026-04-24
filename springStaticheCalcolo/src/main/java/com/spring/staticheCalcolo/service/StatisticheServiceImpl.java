package com.spring.staticheCalcolo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.staticheCalcolo.dao.DAOStaticheImpl;
import com.spring.staticheCalcolo.entity.TipoOperazione;
@Service
public class StatisticheServiceImpl implements StatisticheService {

	@Autowired
	private DAOStaticheImpl dao; 
	
	@Override
	public List<Integer> listaOperazioni() {
		List<Integer> lista = dao.frequenzaUsoOperazioni(); 
		if(lista == null) {
			throw new NullPointerException("Errore! La lista è null");
		}
		return lista;
	}

	@Override
	public int selectOperazione(TipoOperazione tipo) {
		int n = dao.usoOperazione(tipo); 
		
		return n;
	}

}
