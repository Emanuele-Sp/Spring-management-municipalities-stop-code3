package com.example.stop_code3_comuni.repository;

import com.example.stop_code3_comuni.model.entity.Comuni;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComuniRepository extends JpaRepository <Comuni, Integer> {

    /**
     * Funzione personalizzata aggiuntiva non presenta in JpaRepository
     * permette la ricerca tramite codice catastale
     * @param codiceCatastale passato nella get permette di identificare il comune corrispondente
     * @return il comune trovato passando il codice catastale
     */
    Comuni findByCodiceCatastale(String codiceCatastale);

    /**
     * Funzione personalizzata aggiuntiva non presenta in JpaRepository
     * permette la ricerca tramite codice catastale
     * @param codiceCatastale passato nella get permette di identificare il comune corrispondente
     * @return TRUE se durante la POST si cerca di inserire un codice catastale gia esistente, altrimenti FALSE
     */
    boolean existsByCodiceCatastale(String codiceCatastale);
}
