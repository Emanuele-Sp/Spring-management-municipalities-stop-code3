package com.example.stop_code3_comuni.response;

import org.springframework.http.HttpStatus;

/**
 * Oggetto di risposta custom per comunicare lo stato e un messaggio nelle risposte HTTP.
 * <p>
 * Utilizzato per trasmettere codici di stato e messaggi personalizzati ai client, ad esempio
 * nelle REST API come parte della risposta JSON.
 */
public class Response {

    /** Codice HTTP restituito. */
    private int code;

    /** Messaggio descrittivo della risposta destinato al client. */
    private String message;

    /**
     * Costruttore della classe Response.
     *
     * @param code    il codice HTTP da restituire (usare HttpStatus per maggior chiarezza)
     * @param message il messaggio informativo collegato al codice
     */
    public Response(HttpStatus code, String message) {
        this.code = code.value();
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Metodo statico helper per creare nuove istanze di Response.
     *
     * @param code    codice HTTP (HttpStatus)
     * @param message messaggio informativo
     * @return una nuova istanza di Response popolata
     */
    public static Response newResponse(HttpStatus code, String message) {
        return new Response(code, message);
    }
}
