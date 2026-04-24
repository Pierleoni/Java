package com.example.base.music;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Player {
	@Autowired
	private Instruments inst; 
	// posso sia averei il mio costuttore che quello di defualt 
	// l'importante è che sia a zero argimenti 
	public Player() {
		// TODO Auto-generated constructor stub
	}
	
	public void playInstruments() {
		this.inst.play();
	}
}
