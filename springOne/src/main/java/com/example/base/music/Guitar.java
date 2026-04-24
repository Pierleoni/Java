package com.example.base.music;

import org.springframework.stereotype.Component;

// com il @Component sa che deve implementare la chitarra e la deve iniettare nel Player
@Component

public class Guitar implements Instruments {

    

	
	@Override
	public void play() {
		System.out.println("I'm playing guitar");
		
	}
	
	
	
}
