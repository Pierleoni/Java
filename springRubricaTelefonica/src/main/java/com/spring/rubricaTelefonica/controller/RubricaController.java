package com.spring.rubricaTelefonica.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.rubricaTelefonica.dto.ContattoTelefonicoDTO;
import com.spring.rubricaTelefonica.dto.ErrorDTO;
import com.spring.rubricaTelefonica.dto.NomeCognomeGruppoContattoTelefonicoDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioAnnoCreazioneDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioNumContattiDTO;
import com.spring.rubricaTelefonica.dto.ProprietarioNumTotaleDTO;
import com.spring.rubricaTelefonica.dto.RubricaDTO;
import com.spring.rubricaTelefonica.service.RubricaService;

@RestController
@RequestMapping(path = "/rubrica")
public class RubricaController {

    @Autowired
    private RubricaService service;


    // ========================= Funzionalità relative alle Rubriche =========================

    // POST — inserisce una nuova rubrica
    // consumes: si aspetta un oggetto RubricaDTO in formato JSON nel body della richiesta
    @PostMapping(path = "/carica", consumes = "application/json")
    public void carica(@RequestBody RubricaDTO dto) {
        service.carica(dto);
    }

    // GET — seleziona una rubrica tramite il suo id
    // produces: restituisce un oggetto RubricaDTO in formato JSON
    // l'id viene passato come PathVariable nell'URL
    @GetMapping(path = "/seleziona/{id}", produces = "application/json")
    public RubricaDTO selezionaPerId(@PathVariable int id) {
        return service.selezionaPerId(id);
    }

    // GET — restituisce tutte le rubriche
    // produces: restituisce una lista di oggetti RubricaDTO in formato JSON
    @GetMapping(path = "/elenco", produces = "application/json")
    public List<RubricaDTO> selectAll() {
        return service.selectAll();
    }

    // DELETE — cancella una rubrica tramite il suo id
    // produces: restituisce la rubrica cancellata in formato JSON
    @DeleteMapping(path = "/cancella/{id}", produces = "application/json")
    public RubricaDTO delete(@PathVariable int id) {
        return service.delete(id);
    }

    // GET — restituisce il proprietario e l'anno di creazione di una rubrica tramite id
    @GetMapping(path = "/proprietarioAnnoCreazione/{id}", produces = "application/json")
    public ProprietarioAnnoCreazioneDTO proprietarioAnnoCreazione(@PathVariable int id) {
        return service.proprietarioAnnoCreazione(id);
    }

    // PATCH — modifica il nome del proprietario di una rubrica tramite id
    // il nuovo nome viene passato come PathVariable nell'URL
    @PatchMapping(path = "/modificaProprietario/{id}/{nuovoProprietario}", produces = "application/json")
    public RubricaDTO modificaNomeProprietario(@PathVariable int id, @PathVariable String nuovoProprietario) {
        return service.modificaNomeProprietario(id, nuovoProprietario);
    }

    // PATCH — modifica l'anno di creazione di una rubrica tramite id
    // il nuovo anno viene passato come PathVariable nell'URL
    @PatchMapping(path = "/modificaAnnoCreazione/{id}/{nuovoAnno}", produces = "application/json")
    public RubricaDTO modificaAnnoCreazione(@PathVariable int id, @PathVariable int nuovoAnno) {
        return service.modificaAnnoCreazione(id, nuovoAnno);
    }

    // GET — restituisce i nomi di tutti i proprietari e il numero totale di rubriche
    @GetMapping(path = "/proprietariNumTotale", produces = "application/json")
    public ProprietarioNumTotaleDTO nomiProprietariNumTotale() {
        return service.nomiProprietariNumTotale();
    }

    // GET — restituisce il proprietario e l'anno di creazione della rubrica più vecchia
    @GetMapping(path = "/annoCreazionePiuVecchio", produces = "application/json")
    public ProprietarioAnnoCreazioneDTO annoCreazionePiuVecchio() {
        return service.annoCreazionePiuVecchio();
    }

    // GET — restituisce gli anni di creazione di tutte le rubriche in ordine crescente
    @GetMapping(path = "/anniCreazioneOrdinati", produces = "application/json")
    public List<Integer> annoCreazioneByOrdered() {
        return service.annoCreazioneByOrdered();
    }

    // GET — restituisce il proprietario e il numero di contatti di una rubrica tramite id
    @GetMapping(path = "/proprietarioNumContatti/{id}", produces = "application/json")
    public ProprietarioNumContattiDTO proprietarioNumeroContatti(@PathVariable int id) {
        return service.proprietarioNumeroContatti(id);
    }


    // ========================= Funzionalità per una data Rubrica =========================

    // POST — inserisce un nuovo contatto in una rubrica
    // l'id della rubrica viene passato come PathVariable
    // il contatto viene passato come oggetto JSON nel body della richiesta
    @PostMapping(path = "/{idRubrica}/contatti/inserisci", consumes = "application/json", produces = "application/json")
    public ContattoTelefonicoDTO insertContatto(@PathVariable int idRubrica, @RequestBody ContattoTelefonicoDTO dto) {
        return service.insertContatto(idRubrica, dto);
    }

    // GET — seleziona un contatto tramite il suo id
    // entrambi gli id vengono passati come PathVariable nell'URL
    @GetMapping(path = "/{idRubrica}/contatti/{idContatto}", produces = "application/json")
    public ContattoTelefonicoDTO selezionaContattoPerId(@PathVariable int idRubrica, @PathVariable int idContatto) {
        return service.selezionaContattoPerId(idRubrica, idContatto);
    }

    // PATCH — modifica tutti i campi di un contatto esistente tranne l'id
    // gli id vengono passati come PathVariable, i nuovi valori nel body della richiesta
    @PatchMapping(path = "/{idRubrica}/contatti/modifica/{idContatto}", consumes = "application/json", produces = "application/json")
    public ContattoTelefonicoDTO modificaContatto(
            @PathVariable int idRubrica,
            @PathVariable int idContatto,
            @RequestBody ContattoTelefonicoDTO dto) {
        return service.modificaContatto(
                idRubrica, idContatto,
                dto.getNome(), dto.getCognome(),
                dto.getNumTelefono(), dto.getGruppoAppartenenza(),
                dto.getDataNascita(), dto.isPreferito());
    }

    // DELETE — cancella un contatto tramite il suo id
    @DeleteMapping(path = "/{idRubrica}/contatti/cancella/{idContatto}", produces = "application/json")
    public ContattoTelefonicoDTO cancellaContatto(@PathVariable int idRubrica, @PathVariable int idContatto) {
        return service.cancellaContatto(idRubrica, idContatto);
    }

    // GET — restituisce tutti i contatti di una rubrica
    @GetMapping(path = "/{idRubrica}/contatti/elenco", produces = "application/json")
    public List<ContattoTelefonicoDTO> selectAllContatto(@PathVariable int idRubrica) {
        return service.selectAllContatto(idRubrica);
    }

    // GET — restituisce il numero totale di contatti di una rubrica
    @GetMapping(path = "/{idRubrica}/contatti/totale", produces = "application/json")
    public int selectTotaleContattiInRubrica(@PathVariable int idRubrica) {
        return service.selectTotaleContattiInRubrica(idRubrica);
    }

    // GET — seleziona un contatto tramite il suo numero di telefono
    // il numero viene passato come PathVariable nell'URL
    @GetMapping(path = "/{idRubrica}/contatti/numero/{numeroTelefono}", produces = "application/json")
    public ContattoTelefonicoDTO selezionaContattoDalNumero(@PathVariable int idRubrica, @PathVariable String numeroTelefono) {
        return service.selezionaContattoDalNumero(idRubrica, numeroTelefono);
    }

    // GET — ricerca i nomi e cognomi dei contatti di un dato gruppo
    @GetMapping(path = "/{idRubrica}/contatti/gruppo/{gruppo}", produces = "application/json")
    public List<NomeCognomeGruppoContattoTelefonicoDTO> cercaNomeCognome(@PathVariable int idRubrica, @PathVariable String gruppo) {
        return service.cercaNomeCognome(idRubrica, gruppo);
    }

    // GET — restituisce il numero di contatti di un dato gruppo
    @GetMapping(path = "/{idRubrica}/contatti/gruppo/{gruppo}/totale", produces = "application/json")
    public long NumeroContattiDiUnGruppo(@PathVariable int idRubrica, @PathVariable String gruppo) {
        return service.NumeroContattiDiUnGruppo(idRubrica, gruppo);
    }

    // DELETE — cancella tutti i contatti di un dato gruppo
    @DeleteMapping(path = "/{idRubrica}/contatti/gruppo/{gruppo}/cancella", produces = "application/json")
    public boolean deleteGruppo(@PathVariable int idRubrica, @PathVariable String gruppo) {
        return service.deleteGruppo(idRubrica, gruppo);
    }

    // PATCH — modifica un contatto da non preferito a preferito
    @PatchMapping(path = "/{idRubrica}/contatti/preferito/{idContatto}", produces = "application/json")
    public ContattoTelefonicoDTO modificaPreferito(@PathVariable int idRubrica, @PathVariable int idContatto) {
        return service.modificaPreferito(idRubrica, idContatto, true);
    }

    // GET — restituisce tutti i contatti preferiti di una rubrica
    @GetMapping(path = "/{idRubrica}/contatti/preferiti", produces = "application/json")
    public List<ContattoTelefonicoDTO> ricercaPreferiti(@PathVariable int idRubrica) {
        return service.ricercaPreferiti(idRubrica);
    }


    // ========================= Gestione degli Errori =========================

    // @ExceptionHandler cattura tutte le eccezioni unchecked lanciate dai metodi di questa Controller
    // moralmente è come un catch — riceve l'eccezione come parametro e la trasforma in una ResponseEntity
    @ExceptionHandler
    public ResponseEntity<ErrorDTO> gestoreErrore(RuntimeException re) {
        ErrorDTO dto = new ErrorDTO(re.getMessage());
        return new ResponseEntity<>(dto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}