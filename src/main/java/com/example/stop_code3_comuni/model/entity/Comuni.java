package com.example.stop_code3_comuni.model.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "comuni")
public class Comuni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    /**
     * ID del comune
     */
    private Integer id;

    /**
     * Nome del comune
     */
    private String nome;

    /**
     * Codice catastale del Comune.
     * Corrisponde alla colonna "codice_catastale" nel database.
     */
    @Column(name = "codice_catastale")
    private String codiceCatastale;

    /**
     * Provincia del comune
     */
    private String provincia;

    /**
     * CAP del comune
     */
    private String cap;

    /**
     * Prefisso del Comune
     */
    private String prefisso;

    /**
     * Mail del Comune
     */
    private String mail;

    /**
     * Pec del Comune
     */
    private String pec;

    /**
     * Telefono del Comune
     */
    private String telefono;

    /**
     * Fax del Comune
     */
    private String fax;

    /**
     * Rappresenta la relazione one-to-one con la coordinata associata al Comune.
     *
     * - Relazione gestita tramite la colonna "id_coordinata" nel database.
     * - La proprietà è serializzata come parte del Comune in JSON grazie a @JsonManagedReference ("comuni-coordinate").
     * - Con CascadeType.ALL, tutte le operazioni sono propagate dalla entità Comune alla coordinata associata.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_coordinata")
    @JsonManagedReference("comuni-coordinate")
    private Coordinate coordinate;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Permette l'identificazione tramite codice catastale
     * @return il comune con uno specifico codice catastale
     */
    public String getCodiceCatastale() {
        return codiceCatastale;
    }

    /**
     * Modifica il valore del codice catastale
     * @param codiceCatastale fornito in ingresso
     */
    public void setCodiceCatastale(String codiceCatastale) {
        this.codiceCatastale = codiceCatastale;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCap() {
        return cap;
    }

    public void setCap(String cap) {
        this.cap = cap;
    }

    public String getPrefisso() {
        return prefisso;
    }

    public void setPrefisso(String prefisso) {
        this.prefisso = prefisso;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPec() {
        return pec;
    }

    public void setPec(String pec) {
        this.pec = pec;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }

    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }
}
