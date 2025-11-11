package com.example.stop_code3_comuni.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "coordinate")
public class Coordinate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    /**
     * ID della coordinata
     */
    private Integer id;

    /**
     * Latitudine della coordinata
     */
    private Double lat;

    /**
     * Longitudine della coordinata
     */
    private Double lng;

    /**
     * Relazione one-to-one con il Comune associato alla coordinata
     *
     * JsonBackReferences serializza il Json ed eviti loop infiniti
     */
    @OneToOne(mappedBy = "coordinate")
    @JsonBackReference("comuni-coordinate")
    private Comuni comuni;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getLat() {
        return lat;
    }

    public void setLat(Double lat) {
        this.lat = lat;
    }

    public Double getLng() {
        return lng;
    }

    public void setLng(Double lng) {
        this.lng = lng;
    }
}
