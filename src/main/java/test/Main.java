package test;

import model.Autor;
import model.Publicacion;
import services.IDAOPublicacion;
import services.ImpIDAOPublicacion;
import java.time.LocalDate;

import java.util.List;


public class Main {
    private static final IDAOPublicacion dao = new ImpIDAOPublicacion();

    public static void main(String[] args) {
        Autor autor = new Autor();
        autor.setNombre("Gabriel García Márquez");
        autor.setNacionalidad("Colombiana");

        Publicacion pub1 = new Publicacion();
        pub1.setTitulo("Cien años de soledad");
        pub1.setDescripcion("Novela mágica");
        pub1.setFecha(LocalDate.now());
        autor.agregarPublicacion(pub1);

        Publicacion pub2 = new Publicacion();
        pub2.setTitulo("El otoño del patriarca");
        pub2.setDescripcion("Novela histórica");
        pub2.setFecha(LocalDate.now());
        autor.agregarPublicacion(pub2);

        dao.create(autor);

        // Listar todos los autores
        List<Autor> lista = dao.getAll("Autor.all", Autor.class);
        lista.forEach(System.out::println);
    }
}
