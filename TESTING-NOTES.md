# Testing Notes (Tutorial 8)

(a) DigitalProductTest covers the price rule (valid and negative price) and the discount rule at both boundaries (0 and 0.20) and just outside them (-0.01 and 0.21); ProductServiceTest covers the found and not-found paths of getProductById and deleteProduct, plus addProduct, getAllProducts and findByName; InMemoryProductRepositoryTest covers save, findById and delete.

(b) In ProductServiceTest the repository is mocked with @Mock, so a failing test points at a business rule in ProductService, not at storage.

(c) Coverage of ProductService is 100%; the main thing still not tested is the Week 1 classes (HelloController, CustomerController, Person), and PhysicalProduct's discount rule.
