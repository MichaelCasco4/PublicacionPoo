package services;

import java.util.List;

public interface IDAOPublicacion {
    <T> List<T> getAll(String namedQuery, Class<T> clazz);
    <T> void create(T entity);
}
