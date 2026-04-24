package com.spring.rubricaTelefonica.dao;

import java.util.List;

import com.spring.rubricaTelefonica.entity.ContattoTelefonico;
import com.spring.rubricaTelefonica.entity.Rubrica;

public interface DAORubricaTelefonica {
	// 1. Inserisci una nuova rubrica
	public void insert(Rubrica rub); 
	// 2. Visualizza una nuova rubrica tramite l'id
	public Rubrica selectByid(int id); 
	
	// 3. Visualizza tutte le rubriche 
	public List<Rubrica> selectAll(); 
	
	// 4. Cancella una rubrica esistente
	public Rubrica delete(int id); 
	
	public void insertContatto(int idRubrica, ContattoTelefonico contatto); 
	
	
	public ContattoTelefonico selezionaContattoPerId(int idRubrica, int idContatto); 
	
	public ContattoTelefonico cancellaContatto(int idRubrica, int idContatto);
	
	public List<ContattoTelefonico> selectAllContatto(int idRubrica);
	public int selectTotaleContattiInRubrica (int idRubrica);
	
	public ContattoTelefonico selezionaContattoDalNumero(int idRubrica, String numeroTelefono); 
	
	
	
	
	
	
	
	
	
	

}
