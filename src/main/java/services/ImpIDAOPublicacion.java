package services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import services.IDAOPublicacion;

import java.util.List;

public class ImpIDAOPublicacion implements IDAOPublicacion {
    @Override
    public <T> List<T> getAll(String namedQuery, Class<T> clazz) {
        EntityManager em = EntityManagerAdmin.createEntityManager();
        try {
            TypedQuery<T> query = em.createNamedQuery(namedQuery, clazz);
            return query.getResultList();

        } catch (Exception e) {

            e.printStackTrace();
        }

        finally {
            em.close();
        }
        return null;
    }

    @Override
    public <T> void create(T entity) {
        EntityManager em = EntityManagerAdmin.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.flush();
            em.getTransaction().commit();
        }
        catch (Exception e) {

            e.printStackTrace();

            em.getTransaction().rollback();
        }
        finally {
            em.close();
        }
    }
}
