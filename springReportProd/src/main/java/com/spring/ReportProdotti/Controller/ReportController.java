package com.spring.ReportProdotti.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.ReportProdotti.Service.ReportService;
import com.spring.ReportProdotti.dto.ProdottoDTO;
import com.spring.ReportProdotti.dto.ProdottoNoIdDTO;
import com.spring.ReportProdotti.dto.ReportDTO;
@RestController
@RequestMapping(path="/prodotti")
public class ReportController {
	@Autowired
	private ReportService service; 
	
	
	@PostMapping(path="/carica", consumes="application/json")
	public void inserisci( @RequestBody ProdottoDTO dto) {
		service.carica(dto); 
	}
	
	
	@GetMapping(path="/elenco", produces="application/json")
	public List<ProdottoNoIdDTO> selezionaElencoProdotti(){
		return service.selectAll(); 
	}
	
	
	@GetMapping(path="/seleziona/{id}", produces="application/json")
	public ProdottoDTO  selezionaProdottoDTO(@PathVariable int id ) {
		return service.selectProdottoById(id); 
	}
	
	@GetMapping(path="/report", produces="application/json")
	public List<ReportDTO> elencoReport(){
		return service.selectReportDTO(); 
	}
	
	

}
