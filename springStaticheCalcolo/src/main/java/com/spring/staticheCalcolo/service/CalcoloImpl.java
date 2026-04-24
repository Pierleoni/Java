package com.spring.staticheCalcolo.service;

import org.springframework.stereotype.Service;

import com.spring.staticheCalcolo.entity.TipoOperazione;

@Service
public class CalcoloImpl implements CalcoloService {

	
	
	
	@Override
	public double calcola(int n1, int n2, TipoOperazione tipo) {
		
		switch (tipo) {
		case SOMMA: {
			
			return n1+n2;
 
		}
		case SOTTRAZIONE: {
			
			return n1-n2; 
			 
		}
		case DIVISIONE: {
			if(n2==0) {
				throw new ArithmeticException("Errore! La divisione per: " + n2 + " non è ammessa."); 
			}
			
			return n1/n2; 
			
		}
		case MOLTIPLICAZIONE: {
			
				return n1*n2;
			
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + tipo);
		}
		
		
		
		
	}

}
