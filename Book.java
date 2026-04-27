package Pratikum_04232026;

public class Book {
    private final String name;
    private final Author author;
    private double price;
    private int qty;

    // Constructor
    public Book(String name, Author author, double price, int qty) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qty = qty;
    }

    // Getter
    public String getName() {
        return name;
    }

    public Author getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    // Setter
    public void setPrice(double price) {
        this.price = price;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    // Method tambahan
    public double getTotalValue() {
        return price * qty;
    }

    // toString
    @Override
    public String toString() {
        return "name=" + name +", author=" + author;
    }
}