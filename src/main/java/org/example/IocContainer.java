package org.example;

import org.example.model.Book;
import org.example.repository.BookRepository;
import org.example.repository.CrudRepository;
import org.example.service.BookService;
import org.example.view.BookController;

public class IocContainer {

    private static IocContainer instance;

    public static synchronized IocContainer getInstance() {
        if (instance == null) {
            instance = new IocContainer();
        }
        return instance;
    }

    public BookService bookService;
    public BookController bookController;
    public CrudRepository<Book> carRepository;


    void init() {
        carRepository = new BookRepository();
        bookService = new BookService(carRepository);
        bookController = new BookController(bookService);
    }

    private IocContainer() {}
}
