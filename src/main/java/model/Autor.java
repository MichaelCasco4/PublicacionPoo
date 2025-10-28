package model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="autor")
@NamedQueries({
        @NamedQuery(name="Autor.all", query="select a from Autor a")
})
public class Autor {

    @Id
    @SequenceGenerator(name="autorSEQ",
            sequenceName="autor_seq",
            allocationSize=1, initialValue=1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "autorSEQ")
    private Integer id;

    private String nombre;
    private String nacionalidad;

    @OneToMany(mappedBy="autor", cascade=CascadeType.ALL, orphanRemoval = true)
    private Set<Publicacion> publicaciones = new HashSet<>();

    public Autor() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public Set<Publicacion> getPublicaciones() { return publicaciones; }
    public void setPublicaciones(Set<Publicacion> publicaciones) { this.publicaciones = publicaciones; }

    public void agregarPublicacion(Publicacion p) {
        publicaciones.add(p);
        p.setAutor(this);
    }

    @Override
    public String toString() {
        return "Autor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                ", publicaciones=" + publicaciones +
                '}';
    }
}
