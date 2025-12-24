package org.example.model;

public class Book extends Model {


    public String name;
    public String author;

    public Book(String name, String author, Long id) {
        this.name = name;
        this.author = author;
        super.id = id;
    }

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
    }
}

