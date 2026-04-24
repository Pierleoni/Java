package com.spring.prodotti.dao;

import java.util.HashMap;
import java.util.Map;

import javax.management.openmbean.KeyAlreadyExistsException;

import org.springframework.stereotype.Repository;

import com.spring.prodotti.entity.Prodotto;

@Repository
public class DAOProdottiImpl implements DAOProdotti {
	
	private Map<Integer, Prodotto> mappa = new HashMap<Integer, Prodotto>(); 
	
	@Override
	public void insert(Prodotto p) {
		if (mappa.containsKey(p.getId())) {
			throw new KeyAlreadyExistsException("La chiave: " + p.getId() + " gia esiste nella mappa");
		}
		mappa.put(p.getId(), p); 
		System.out.println("Il prodotto: " + p.getId() + " ," + p.getDescrizione() + " è stato inserito nella mappa");
		
	}
	
	@Override
	public Prodotto selectById(int id) {
		Prodotto p = mappa.get(id); 
		if(p == null) {
			throw new RuntimeException("id inesistente"); 
		}
		return p; 
	}
}
