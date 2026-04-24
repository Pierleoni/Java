package com.example.base.controller;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/home")
public class CalcolatriceController {

    
	
	// questo è il costruttore che Spring vede se non metto il costruttore
	// Spring chiama sempre il costruttore a zero argomenti; quindi quello di defualt
	// 
	public CalcolatriceController() {
		System.out.println("Sta costruendo calcolatriceController");
	}
	@GetMapping(path ="/somma")
	public int somma (int a, int b) {
		return a + b; 
	}
	
	@GetMapping(path ="/sottrazione")
	public int sottrazione (int n, int m) {
//		if(n<m) {
//			throw new ArithmeticException("Errore! L'operando a sinistra deve essere maggiore dello operando a destra");
//		}
		return n-m; 
	}
	
	
	@GetMapping(path="/molti")
	public int moltiplicazione(int n, int m) {
		return n*m; 
	}
	
	@GetMapping(path ="/divisione")
	public double divisione(int a, int b) {
		if(b<=0) {
			throw new ArithmeticException("Errore! Divisione per zero");
		}
		return a/b; 
	}
	
	
	
	
}

