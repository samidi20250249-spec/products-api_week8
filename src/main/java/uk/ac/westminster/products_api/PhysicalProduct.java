package uk.ac.westminster.products_api;

// A PhysicalProduct IS-A Product because it has an id, a name and a price like every product - it is just shipped in a box.
// A ShoppingCart would NOT pass this test: a cart is not a product, it HAS products (HAS-A = a field, not extends).
public class PhysicalProduct extends Product implements Discountable {

    private double weightKg;
    private String dimensions;
    private double discountedPrice;

    // (a) empty no-arg constructor for Jackson
    public PhysicalProduct() {
    }

    // (b) full constructor
    public PhysicalProduct(Long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);   // MUST be the first statement
        this.weightKg = weightKg;
        this.dimensions = dimensions;
        this.discountedPrice = price;
    }

    // Tutorial 5, Activity 2: my own override, mentioning the weight
    @Override
    public String getSummary() {
        return "Physical: " + getName() + " | Weight: " + weightKg + " kg";
    }

    // Tutorial 5, Activity 4: shipping is never discounted, so cap the rate at 20%
    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

    // (c) getters
    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}
