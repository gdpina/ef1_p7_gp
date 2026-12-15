package ec.edu.uce.pa.paquete.vehiculos.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditorias")
public class Auditoria {

    @Id
    @Column(name = "audi_id")
    @SequenceGenerator(name = "audi_seq", sequenceName = "audi_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audi_seq")
    private Integer id;

    @Column(name = "audi_nombreMetodo")
    private String nombreMEtodo;

    @Column(name = "audi_fechaEjecucion")
    private LocalDateTime fechaEjecucion;

    @Column(name = "audi_tiempoEjecucion")
    private Long tiempoEjecuion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMEtodo() {
        return nombreMEtodo;
    }

    public void setNombreMEtodo(String nombreMEtodo) {
        this.nombreMEtodo = nombreMEtodo;
    }

    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public Long getTiempoEjecuion() {
        return tiempoEjecuion;
    }

    public void setTiempoEjecuion(Long tiempoEjecuion) {
        this.tiempoEjecuion = tiempoEjecuion;
    }

    

}
