package org.example.repository;

import org.example.model.Model;

import java.util.Collection;
import java.util.List;

public interface CrudRepository<T extends Model> {

    T create(T object);

    T update(T object);

    T read(Long id);

    Collection<T> readByIds(List<Long> id);

    Collection<T> readAll();

    boolean delete(Long id);

}
