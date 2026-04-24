package com.spring.staticheCalcolo.controller;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.staticheCalcolo.entity.TipoOperazione;
import com.spring.staticheCalcolo.service.CalcoloService;


@RestController
@RequestMapping(path="operazioni")
public class Controller {
	@Autowired
	private CalcoloService service; 
	
	
	@GetMapping(path="/operazione", produces = "application/json")
	public double calcola(int n1, int n2, TipoOperazione tipo) {
		return service.calcola(n1, n2, tipo); 
	}
	
}
