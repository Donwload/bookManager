package org.example.service;

import org.example.model.Book;
import org.example.model.Reader;
import org.example.repository.CrudRepository;

public class ReaderService {

    private CrudRepository<Reader> driverCrudRepository;
    private CrudRepository<Book> carCrudRepository;

    public Reader getById(Long id) {
        Reader reader = driverCrudRepository.read(id);

        reader.books = carCrudRepository.readByIds(reader.booksId).parallelStream().toList();
        return reader;
    }
}
