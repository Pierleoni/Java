package com.spring.rubricaTelefonica.dto;

// questa classe rappresenta il parametro T della ResponseEntity
// ovvero tutte le risposte di errore in caso si verifichi una eccezzione che Spring serializza e inserisce nel body
// della ResponseEntity in caso di eccezzione
public class ErrorDTO {
	// Ha un solo attributo che è il messaggio
	private String msg;

	
	public ErrorDTO() {
		
	}

	public ErrorDTO(String msg) {
		
		this.msg = msg;
	}

	public String getMsg() {
		return msg;
	} 
	
	
	
	
}
