package com.example.stop_code3_comuni.controller;

import com.example.stop_code3_comuni.model.entity.Comuni;
import com.example.stop_code3_comuni.model.entity.Coordinate;
import com.example.stop_code3_comuni.repository.ComuniRepository;
import com.example.stop_code3_comuni.response.Response;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/comuni")
public class ComuniController {

    /**
     * Repository per la gestione delle operazioni di accesso dati sull'entità Comuni.
     */
    private ComuniRepository comuniRepository;

    /**
     * Costruttore del controller con injection del repository.
     *
     * @param comuniRepository repository per la gestione delle entità Comuni
     */
    @Autowired
    public ComuniController(ComuniRepository comuniRepository) {
        this.comuniRepository = comuniRepository;
    }

    /**
     * Restituisce la lista di tutti i Comuni presenti nel database.
     *
     * @return ResponseEntity contenente una mappa con il messaggio di risposta
     * e la lista dei Comuni, oppure NOT_FOUND se la lista è vuota.
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllComuni() {
        List<Comuni> comuni = comuniRepository.findAll();
        Map<String, Object> map = new HashMap<>();
        if (comuni.isEmpty()) {
            Response res = Response.newResponse(HttpStatus.NOT_FOUND, "Lista vuota");
            map.put("response", res);
            map.put("Comune", null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
        Response res = Response.newResponse(HttpStatus.ACCEPTED, "La tua lista di comuni");
        map.put("response", res);
        map.put("Comune", comuni);
        return ResponseEntity.accepted().body(map);
    }

    /**
     * Ricerca del comune tramite il suo codice catastale
     *
     * @param codice_catastale del Comune ricercato
     * @return ResponseEntity con il messaggio e il Comune trovato, altrimenti NOT_FOUND.
     */
    @GetMapping("/{codice_catastale}")
    public ResponseEntity<Map<String, Object>> findByCodiceCatastale(@PathVariable String codice_catastale) {
        Comuni comune = comuniRepository.findByCodiceCatastale(codice_catastale);
        Map<String, Object> map = new HashMap<>();
        if (comune == null) {
            Response res = Response.newResponse(HttpStatus.NOT_FOUND, "Comune non trovato");
            map.put("response", res);
            map.put("Comune", null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
        Response res = Response.newResponse(HttpStatus.OK, "Comune trovato tramite codice catastale");
        map.put("response", res);
        map.put("Comune", comune);
        return ResponseEntity.ok().body(map);
    }

    /**
     * Crea un nuovo Comune.
     *
     * @param comune Comune da aggiungere
     * @return ResponseEntity con messaggio di creazione oppure BAD_REQUEST se esiste già
     */
    @PostMapping
    public ResponseEntity<Response> createComune(@RequestBody Comuni comune) {
        if (comuniRepository.existsByCodiceCatastale(comune.getCodiceCatastale())) {
            Response res = Response.newResponse(HttpStatus.BAD_REQUEST, "Comune gia presente!");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }
        comuniRepository.save(comune);
        Response res = Response.newResponse(HttpStatus.CREATED, "Comune creato!");
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    /**
     * Aggiorna un Comune identificato tramite codice catastale.
     *
     * @param codice_catastale codice catastale del Comune da aggiornare
     * @param comune           dati aggiornati da applicare
     * @return ResponseEntity con messaggio e risultato, errori specifici per cause note
     */
    @PutMapping("{codice_catastale}")
    public ResponseEntity<Map<String, Object>> updateComune(@PathVariable String codice_catastale, @RequestBody Comuni comune) {
        Comuni updateComune = comuniRepository.findByCodiceCatastale(codice_catastale);
        Map<String, Object> map = new HashMap<>();
        Response res;
        if (updateComune == null) {
            res = new Response(HttpStatus.NOT_FOUND, "Comune non trovato");
            map.put("response", res);
            map.put("Comune", null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }

        if (comune.getCoordinate() == null) {
            res = new Response(HttpStatus.NOT_MODIFIED, "Le coordinate non sono scritte correttamente");
            map.put("response", res);
            map.put("Comune", comune);
            return ResponseEntity.status(HttpStatus.NOT_MODIFIED).body(map);
        }


        Comuni existingComune = comuniRepository.findByCodiceCatastale(comune.getCodiceCatastale());
        if (existingComune != null) {
            res = new Response(HttpStatus.ALREADY_REPORTED, "Il comune è gia presente nel DB");
            map.put("response", res);
            map.put("Comune", comune);
            return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body(map);
        }

        Coordinate coord = updateComune.getCoordinate();
        coord.setLat(comune.getCoordinate().getLat());
        coord.setLng(comune.getCoordinate().getLng());

        // Questa funzione di Spring permette di copiare
        // tutto l'oggetto passato nel body tranne i campi a tua scelta
        // in questo caso "id" e "coordinate".
        BeanUtils.copyProperties(comune, updateComune, "id", "coordinate");
        comuniRepository.save(updateComune);
        res = Response.newResponse(HttpStatus.OK, "Comune aggiornato");
        map.put("response", res);
        map.put("Comune", comune);
        return ResponseEntity.ok(map);
    }

    /**
     * Elimina un Comune in base al codice catastale.
     *
     * @param codice_catastale codice catastale del Comune da eliminare
     * @return ResponseEntity con messaggio di eliminazione e Comune eliminato,
     * oppure NOT_FOUND se il Comune non esiste
     */
    @DeleteMapping("{codice_catastale}")
    public ResponseEntity<Map<String, Object>> deleteComune(@PathVariable String codice_catastale) {
        HashMap map = new HashMap<>();
        if (!comuniRepository.existsByCodiceCatastale(codice_catastale)) {
            Response res = Response.newResponse(HttpStatus.NOT_FOUND, "Nessun comune presente con il seguente codice catastale");
            map.put("response", res);
            map.put("Comune", null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }

        Comuni comune = comuniRepository.findByCodiceCatastale(codice_catastale);
        comuniRepository.delete(comune);
        Response res = Response.newResponse(HttpStatus.NO_CONTENT, "Comune eliminato");
        map.put("response", res);
        map.put("Comune", comune);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(map);
    }
}
