package com.spring.ReportProdotti.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.management.openmbean.KeyAlreadyExistsException;

import org.springframework.stereotype.Repository;

import com.spring.ReportProdotti.entity.Prodotto;
@Repository
public class DAOReportProdottiImpl implements DAOReportProdotti {
Map<Integer, Prodotto> mappaProdotti = new HashMap<Integer, Prodotto>(); 
	@Override
	public void carica(Prodotto p) {
		if(mappaProdotti.containsKey(p.getId())) {
			throw new KeyAlreadyExistsException("Errore! L'id: " + p.getId() + " è gia presente nella mappa"); 
		}
		mappaProdotti.put(p.getId(), p); 
		System.out.println(
			    "Il Prodotto: {\n" +
			    "  \"id\": "                  + p.getId()              + ",\n" +
			    "  \"marca\": \""             + p.getMarca()           + "\",\n" +
			    "  \"modello\": \""           + p.getModello()         + "\",\n" +
			    "  \"descrizione\": \""       + p.getDescrizione()     + "\",\n" +
			    "  \"categoria\": \""         + p.getCategoria()       + "\",\n" +
			    "  \"prezzoConsigliato\": "   + p.getPrezzoConsigliato() + ",\n" +
			    "  \"prezzoMassimo\": "       + p.getPrezzoMassimo()   + ",\n" +
			    "  \"quantità\": "            + p.getQuantità()        + "\n" +
			    "}"
			);
	}

	@Override
	public List<Prodotto> selectAll() {
		// TODO Auto-generated method stub
		return new ArrayList<Prodotto>(mappaProdotti.values()); 
	}

	@Override
	public Prodotto selectById(int idProdotto) {
		Prodotto p = mappaProdotti.get(idProdotto); 
		if(p == null) {
			throw new RuntimeException("Id inesistente"); 
		}
		return p; 
	}

}
