package com.spring.rubricaTelefonica.service;

import java.time.LocalDate;
import java.util.List;

import com.spring.rubricaTelefonica.dto.ContattoTelefonicoDTO;
import com.spring.rubricaTelefonica.dto.NomeCognomeGruppoContattoTelefonicoDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioAnnoCreazioneDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioNumContattiDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioNumTotaleDTO;

import com.spring.rubricaTelefonica.dto.RubricaDTO;

public interface RubricaService {
	// metodo astratto che restituisce void per caricare oggetti RubricaDTO
	public void carica(RubricaDTO rDTO); 
	
	// Metodo astratto che restituisce oggetti di RubricaDTO 
	// Seleziona e restituisce oggetti della RubricaDTO a partire dal suo ID 
	
	public RubricaDTO selezionaPerId(int id);
	
	
	// Metodo astratto che Restituisce una Lista di oggetti di RubricaDTO
	public List<RubricaDTO> selectAll(); 
	
	
	public RubricaDTO delete(int id); 
	
	
	public ProprietarioAnnoCreazioneDTO proprietarioAnnoCreazione(int id); 
	
	public RubricaDTO modificaNomeProprietario(int id, String nuovoProprietario); 
	
	public RubricaDTO modificaAnnoCreazione(int id, int nuovoAnno); 
	
	public ProprietarioNumTotaleDTO nomiProprietariNumTotale(); 
	
	public ProprietarioAnnoCreazioneDTO annoCreazionePiuVecchio(); 
	
	
	public List<Integer> annoCreazioneByOrdered(); 
	
	
	public ProprietarioNumContattiDTO proprietarioNumeroContatti(int id); 
	
	
	// ==================== Funzionalità per una data Rubrica ===========================================
	
	public ContattoTelefonicoDTO insertContatto(int idRubrica, ContattoTelefonicoDTO dto);
	
	public ContattoTelefonicoDTO selezionaContattoPerId(int idRubrica, int idContatto);
	
	public ContattoTelefonicoDTO cancellaContatto(int idRubrica, int idContatto);
	
	public List<ContattoTelefonicoDTO> selectAllContatto(int idRubrica);
	public int selectTotaleContattiInRubrica(int idRubrica); 
	
	public ContattoTelefonicoDTO selezionaContattoDalNumero(int idRubrica, String numeroTelefono);
	
	// modifica i dati un contatto già esistente eccetto il suo id
	public ContattoTelefonicoDTO modificaContatto(int idRubrica,int idContatto, String nuovoNome, String nuovoCognome, String nuovoNumero, String nuovoGruppo, LocalDate nuovoAnnoNascita, boolean isPreferito );
	
	
	// Cerca il nome e il cognome Ricerca il nome e il cognome dei contatti di un dato gruppo 

	public List<NomeCognomeGruppoContattoTelefonicoDTO> cercaNomeCognome(int idRubrica,String gruppo);
	
	
	//Ricerca il numero di contatti di un dato gruppo

	public long NumeroContattiDiUnGruppo(int idRubrica, String gruppo); 
	
	//Cancella un gruppo di una rubrica (cioè tutti i contatti appartenenti ad un dato gruppo)

	public boolean deleteGruppo(int idRubrica, String gruppo); 
	
	//Modifica un contatto da NON preferito a preferito

	public ContattoTelefonicoDTO modificaPreferito(int idRubrica, int idContatto,boolean preferito); 
	
	// Ricerca tutti i preferiti 
	public List<ContattoTelefonicoDTO> ricercaPreferiti(int idRubrica); 
}
