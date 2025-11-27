package com.taller.apicambiomoneda.entidades;

import java.time.LocalDate;
import org.hibernate.annotations.GenericGenerator;
import jakarta.persistence.*;

@Entity
@Table(name = "cambiomoneda")
public class CambioMoneda {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_cambiomoneda")
    @GenericGenerator(name = "secuencia_cambiomoneda", strategy = "increment")
    private Long id;
    @ManyToOne
    @JoinColumn(name = "idmoneda", referencedColumnName = "id", nullable = false)
    private Moneda moneda;
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;
    @Column(name = "valor", nullable = false)
    private Double valor;
    public CambioMoneda() {}
    public CambioMoneda(Long id, Moneda moneda, LocalDate fecha, Double valor) {
        this.id = id;
        this.moneda = moneda;
        this.fecha = fecha;
        this.valor = valor;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Moneda getMoneda() { return moneda; }
    public void setMoneda(Moneda moneda) { this.moneda = moneda; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }
}
