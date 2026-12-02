package dam.castellet2627;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "esports")
public class Esport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nombre")
    private String nombre;

    @OneToMany(mappedBy = "esport", fetch = FetchType.LAZY)
    private List<Atleta> atletes = new ArrayList<>();

    public Esport() {
    }

    public Esport(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Esport(String nombre) {
        this.nombre = nombre;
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

    public List<Atleta> getAtletes() {
        return atletes;
    }

    public void setAtletes(List<Atleta> atletes) {
        this.atletes = atletes;
    }

    @Override
    public String toString() {
        return id + ". " + nombre;
    }
}