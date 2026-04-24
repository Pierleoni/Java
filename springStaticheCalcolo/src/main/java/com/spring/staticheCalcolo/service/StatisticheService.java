package com.spring.staticheCalcolo.service;

import java.util.List;

import com.spring.staticheCalcolo.entity.TipoOperazione;

public interface StatisticheService {
	public List<Integer> listaOperazioni(); 
	public int selectOperazione(TipoOperazione tipo); 

}
