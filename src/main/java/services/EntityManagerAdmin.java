package services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerAdmin {
    private static final String UNIDAD_PERSISTENCE = "Examen";

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory(UNIDAD_PERSISTENCE);

    private EntityManagerAdmin() {}

    public static EntityManager createEntityManager() {
        return emf.createEntityManager();
    }

    public static void closeFactory() {
        if(emf.isOpen()) emf.close();
    }
}
