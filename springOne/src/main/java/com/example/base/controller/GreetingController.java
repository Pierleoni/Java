package com.example.base.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
// Questa annotazione indica a Spring che deve istanziare e giestire questa classe (IoC)
@RestController
// mappatura della richiesta che instrada verso questa classe 
// Si mettono sempre percorsi relativi
// questo argomento serve per indicare che nell'url si aggiunge la resourve saluti va a cercare in questa classe i metodi 
@RequestMapping(path="/saluti")
public class GreetingController {
	// dichiaro costruttore personale anche in questa classe con un print dentro 
	public GreetingController() {
		System.out.println("Sto inizializzando GreetingController");
	}
	// il verbo che si mette nel mapping non influenza l'azione della classe di bussiness
	// ora dopo /saluti dobbiamo mettere la risorsa /generici e quindi va a restituire l'hello, world
	@GetMapping(path = "/generici")
	public String helloWorld() {
		return "Ciao, mondo!"; 
	}
	
	
	@GetMapping(path="/pers")
	public String hello(String s) {
		return "Ciao " + s; 
	}
	
	

}
