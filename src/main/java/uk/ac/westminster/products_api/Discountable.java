package uk.ac.westminster.products_api;

// Tutorial 5, Activity 4: a contract. No bodies, no fields, no constructor.
// Any class that implements this promises to provide both methods.
public interface Discountable {

    void applyDiscount(double rate);

    double getDiscountedPrice();
}
