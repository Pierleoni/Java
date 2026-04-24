package com.example.base;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.base.music.Player;

@SpringBootApplication
public class SpringOneApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringOneApplication.class, args);
		// sto dicendo crea l'oggetto di quella classe
		// 
		Player p = context.getBean(Player.class); // chiama il costruttore 0 argomenti(0 args)
		
		p.playInstruments();
		
	}

}
