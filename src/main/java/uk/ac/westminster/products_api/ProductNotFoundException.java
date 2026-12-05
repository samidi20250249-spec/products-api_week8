package uk.ac.westminster.products_api;

// Tutorial 6: thrown when a product id does not exist.
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product with id " + id + " not found");
    }
}
