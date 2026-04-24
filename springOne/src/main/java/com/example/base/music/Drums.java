package com.example.base.music;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Drums implements Instruments{

	@Override
	public void play() {
		System.out.println("I'm playing drum");
		
	}
	
}
