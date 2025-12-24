package org.example.service;

import org.example.model.Book;
import org.example.repository.CrudRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/// работа с БизнесЛогикой [org.example.model.Car]
public class BookService {

    public BookService(CrudRepository<Book> bookRepository) {
        this.bookRepository = bookRepository;
    }

    private final CrudRepository<Book> bookRepository;

    public void createBook(String name, String author) {
        Book book = new Book(name, author);
        bookRepository.create(book);
    }

    public List<Book> getBookByAuthor(String author) {
        Collection<Book> bookList = bookRepository.readAll();
        /// история про бизнес логику
        List<Book> result = new ArrayList<>();
        for (Book book : bookList) {
            if (book.author.equals(author)) {
                result.add(book);
            }
        }

        return result;
    }

    public List<Book> readAll() {
        return new ArrayList<>(bookRepository.readAll());
    }
}
