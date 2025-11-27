package com.taller.apicambiomoneda.entidades;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.GenericGenerator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "moneda")
public class Moneda {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_moneda")
    @GenericGenerator(name = "secuencia_moneda", strategy = "increment")
    private Long id;
    @Column(name = "moneda", length = 100, unique = true, nullable = false)
    private String nombre;
    @Column(name = "simbolo", length = 10, nullable = false)
    private String simbolo;
    @JsonIgnore
    @OneToMany(mappedBy = "moneda")
    private List<CambioMoneda> cambios = new ArrayList<>();
    public Moneda() {}
    public Moneda(Long id, String nombre, String simbolo) {
        this.id = id;
        this.nombre = nombre;
        this.simbolo = simbolo;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getSimbolo() { return simbolo; }
    public void setSimbolo(String simbolo) { this.simbolo = simbolo; }
    public List<CambioMoneda> getCambios() { return cambios; }
    public void setCambios(List<CambioMoneda> cambios) { this.cambios = cambios; }
}
