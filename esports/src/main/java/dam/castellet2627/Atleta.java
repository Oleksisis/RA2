package dam.castellet2627;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "deportistas")
public class Atleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod")
    private int id;

    @Column(name = "nombre")
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cod_deporte")
    private Esport esport;

    public Atleta() {
    }

    public Atleta(int id, String nombre, Esport esport) {
        this.id = id;
        this.nombre = nombre;
        this.esport = esport;
    }

    public Atleta(String nombre, Esport esport) {
        this.nombre = nombre;
        this.esport = esport;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Esport getEsport() {
        return esport;
    }

    public void setEsport(Esport esport) {
        this.esport = esport;
    }

    public int getCodDeporte() {
        return esport != null ? esport.getId() : 0;
    }

    @Override
    public String toString() {
        return "Atleta: " + nombre + " (Codi Esport: " + getCodDeporte() + ")";
    }
}