package org.example.view;

import org.example.model.Book;
import org.example.service.BookService;

import java.util.List;

///  взаимодействие с клиентом
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    public void printBookByAuthor(String author) {
        List<Book> bookList = bookService.getBookByAuthor(author);
        for (Book book : bookList) {
            System.out.println(book);
        }
    }

    public void createBook(String name, String author) {
        bookService.createBook(name, author);
    }

}
