package com.spring.ReportProdotti.dao;

import java.util.List;


import com.spring.ReportProdotti.entity.Prodotto;

public interface DAOReportProdotti {
	public void carica(Prodotto p); 
	
	public List<Prodotto> selectAll(); 
	
	
	public Prodotto selectById(int idProdotto); 
	

}
