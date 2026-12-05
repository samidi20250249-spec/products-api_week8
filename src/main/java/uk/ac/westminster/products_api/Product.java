package uk.ac.westminster.products_api;

// Tutorial 5: abstract - nobody can create a "plain" Product any more.
// The constructors stay, because the subclasses still call them with super(...).
public abstract class Product {

    private Long id;
    private String name;
    private double price;

    // No-arg constructor: Jackson needs this to build a subclass from a POST body
    public Product() {
    }

    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Tutorial 5, Activity 3: no body. Product cannot answer this question,
    // so every concrete subclass MUST answer it.
    public abstract String getSummary();

    // ---- Getters (from Tutorial 2) ----
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // ---- Setters (new in Tutorial 3, Activity 1 Task 1) ----
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Price rule from Lecture 2 - tested in Tutorial 8
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
}
