package com.spring.ReportProdotti.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.ReportProdotti.dao.DAOReportProdottiImpl;
import com.spring.ReportProdotti.dto.ProdottoDTO;
import com.spring.ReportProdotti.dto.ProdottoNoIdDTO;
import com.spring.ReportProdotti.dto.ReportDTO;
import com.spring.ReportProdotti.entity.Prodotto;
import com.spring.ReportProdotti.mapper.Mapper;
@Service
public class ProdottoServiceImpl implements ReportService {
	@Autowired
	private DAOReportProdottiImpl dao; 

	@Override
	public void carica(ProdottoDTO dto) {
		Prodotto p = Mapper.daProdottoDTOAProdotto(dto); 
		dao.carica(p);

	}

	@Override
	public List<ProdottoNoIdDTO> selectAll() {
		List<Prodotto> listaProdotti = dao.selectAll(); 
		List<ProdottoNoIdDTO> listaDTO = listaProdotti.stream()
				.map(p->Mapper.daProdottoAProdottoNoId(p))
				.collect(Collectors.toList()); 
		
		return listaDTO;
	}

	@Override
	public ProdottoDTO selectProdottoById(int idProdotto) {
		Prodotto p = dao.selectById(idProdotto); 
		if(p==null) {
			throw new NullPointerException("Errore! Prodotto non trovato"); 
		}
		ProdottoDTO dto = Mapper.daProdottoAProdottoDTO(p); 
		return dto;
	}

	@Override
	public List<ReportDTO> selectReportDTO() {
		List<Prodotto> listaReportProdotti = dao.selectAll(); 
		List<ReportDTO> listaReportDTO = listaReportProdotti.stream()
				.map(p ->Mapper.generaReportDaProdotti(listaReportProdotti))
				.collect(Collectors.toList()); 
		
		return listaReportDTO;
	}

}
