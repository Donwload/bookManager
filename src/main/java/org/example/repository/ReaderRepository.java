package org.example.repository;

import org.example.model.Reader;

import java.util.Collection;
import java.util.List;

public class ReaderRepository implements CrudRepository<Reader>{
    @Override
    public Reader create(Reader object) {
        return null;
    }

    @Override
    public Reader update(Reader object) {
        return null;
    }

    @Override
    public Reader read(Long id) {
        return null;
    }

    @Override
    public Collection<Reader> readByIds(List<Long> id) {
        return List.of();
    }

    @Override
    public Collection<Reader> readAll() {
        return List.of();
    }

    @Override
    public boolean delete(Long id) {
        return false;
    }
}
