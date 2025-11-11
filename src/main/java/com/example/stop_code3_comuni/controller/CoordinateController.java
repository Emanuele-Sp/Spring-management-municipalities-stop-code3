package com.example.stop_code3_comuni.controller;

import com.example.stop_code3_comuni.model.entity.Coordinate;
import com.example.stop_code3_comuni.repository.CoordinateRepository;
import com.example.stop_code3_comuni.response.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/coordinate")
public class CoordinateController {

    /**
     * Repository per la gestione delle operazioni di accesso dati sull'entità Coordinate.
     */
    private CoordinateRepository coordinateRepository;

    /**
     * Mappa generica per memorizzare coppie chiave-valore di qualsiasi tipo.
     */
    private Map<String, Object> map = new HashMap<>();


    /**
     * Costruttore del controller con Injection del repository
     *
     * @param coordinateRepository
     */
    @Autowired
    public CoordinateController(CoordinateRepository coordinateRepository) {
        this.coordinateRepository = coordinateRepository;
    }

    /**
     * Restituisce la lista delle coordinate associate ai comuni
     *
     * @return ResponseEntity contenente una mappa con il messaggio di risposta
     * * e la lista delle coordinate, oppure NOT_FOUND se la lista è vuota.
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> findAll() {
        List<Coordinate> allCoordinate = coordinateRepository.findAll();

        if (allCoordinate.isEmpty()) {
            Response res = Response.newResponse(HttpStatus.NOT_FOUND, "Lista vuota");
            map.put("response", res);
            map.put("Coordinate", null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
        Response res = Response.newResponse(HttpStatus.OK, "Le coordinate dei comuni");
        map.put("response", res);
        map.put("Coordinate", allCoordinate);
        return ResponseEntity.ok().body(map);
    }

    /**
     * Aggiorna le coordinate (latitudine e longitudine) di una entità Coordinate identificata tramite il suo ID.
     *
     * @param id         l'identificativo della coordinata da aggiornare
     * @param coordinate l'oggetto Coordinate con i nuovi valori per latitudine e longitudine
     * @return una ResponseEntity contenente una mappa con:
     * "response": oggetto di risposta con messaggio e codice HTTP
     * "Coordinata": la coordinata aggiornata;
     * restituisce NOT_FOUND se l'id specificato non esiste nel database
     */
    @PutMapping("{id}")
    public ResponseEntity<Map<String, Object>> updateCoordinate(@PathVariable Integer id, @RequestBody Coordinate coordinate) {

        if (!coordinateRepository.existsById(id)) {
            Response res = Response.newResponse(HttpStatus.NOT_FOUND, "Coordinata non trovata");
            map.put("response", res);
            map.put("Coordinata", null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
        }
        Coordinate updateCoordinate = coordinateRepository.findById(id).get();
        updateCoordinate.setLat(coordinate.getLat());
        updateCoordinate.setLng(coordinate.getLng());
        coordinateRepository.save(updateCoordinate);

        Response res = Response.newResponse(HttpStatus.ACCEPTED, "Coordinata aggiornata");
        map.put("response", res);
        map.put("Coordinata", updateCoordinate);
        return ResponseEntity.accepted().body(map);
    }
}
