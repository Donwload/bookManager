package org.example;


public class Main {
    public static void main(String[] args) {


        /// логика инициализации
        IocContainer container = IocContainer.getInstance();
        container.init();

        container.bookController.createBook("123", "black");
        container.bookController.createBook("1235", "yellow");
        container.bookController.createBook("1234", "blue");
        container.bookController.createBook("122343", "black");
        container.bookController.createBook("131233", "black");
        container.bookController.printBookByAuthor("black");
    }
}
