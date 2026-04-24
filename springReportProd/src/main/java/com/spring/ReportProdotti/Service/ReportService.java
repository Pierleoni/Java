package com.spring.ReportProdotti.Service;

import java.util.List;

import com.spring.ReportProdotti.dto.ProdottoDTO;
import com.spring.ReportProdotti.dto.ProdottoNoIdDTO;
import com.spring.ReportProdotti.dto.ReportDTO;

public interface ReportService {
	
	public void carica(ProdottoDTO dto); 
	
	public List<ProdottoNoIdDTO> selectAll(); 
	
	public ProdottoDTO selectProdottoById(int idProdotto); 
	
	public List<ReportDTO> selectReportDTO(); 

}
