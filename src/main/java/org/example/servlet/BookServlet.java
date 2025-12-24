package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.Book;
import org.example.repository.BookRepository;
import org.example.service.BookService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/books")
public class BookServlet extends HttpServlet {

    private BookService bookService;

    @Override
    public void init() {
        BookRepository repository = new BookRepository();
        this.bookService = new BookService(repository);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String author = req.getParameter("author");
        List<Book> books;

        if (author != null && !author.trim().isEmpty()) {
            books = bookService.getBookByAuthor(author);
        } else {
            books = bookService.readAll();
        }

        out.println("<h2>Books</h2>");
        out.println("<ul>");
        for (Book book : books) {
            out.println("<li>" + book.name + " — " + book.author + " (ID: " + book.id + ")</li>");
        }
        out.println("</ul>");

        out.println("<form method='post'>");
        out.println("Name: <input name='name' required> ");
        out.println("Author: <input name='author' required> ");
        out.println("<button type='submit'>Add Book</button>");
        out.println("</form>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        String author = req.getParameter("author");
        bookService.createBook(name, author);
        resp.sendRedirect("/books");
    }
}