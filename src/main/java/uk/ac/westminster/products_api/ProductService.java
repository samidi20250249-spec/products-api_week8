package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

// Business logic only - no HTTP code and no storage code in this class.
@Service
public class ProductService {

    // Tutorial 7: the interface, never the implementation.
    private final ProductRepository repository;

    // Constructor injection - no @Autowired needed with one constructor.
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product addProduct(Product product) {
        product.setId(null);               // a new product always gets a fresh id
        return repository.save(product);
    }

    // Tutorial 6 behaviour kept: throws (-> 404) instead of returning null.
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id) {
        getProductById(id);                // throws 404 if it is not there
        repository.delete(id);
    }

    // Search is a business rule, so it stays in the service.
    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    // Tutorial 5: one line in the loop - no instanceof, no casts.
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}
