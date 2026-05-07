package baigioi2;

public class Book {
    String title;
    String author;
    double price;

    public Book() {}

    public void printInfo() {
        System.out.println("Book title: " +title);
        System.out.println("Book author: " +author);
        System.out.println("Book price: " +price);
    }
}
