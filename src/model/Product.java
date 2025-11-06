package model;

public class Product {
    private String id;
    private String name;
    private double price;
    private String category;
    private String brand;

    public Product(String id, String name, double price, String category, String brand) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.brand = brand;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getBrand() { return brand; }

    @Override
    public String toString() {
        return String.format("%s (%s) - ₩%,.0f", name, category, price);
    }
}