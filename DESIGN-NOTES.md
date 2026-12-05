# Design Notes (Tutorial 7)

(a) Modularity: ProductService depends only on the ProductRepository interface (repository/ProductRepository.java), so storage is kept apart from business rules such as findByName.

(b) Testability: ProductService now receives its repository through its constructor, so a test can pass in a Mockito fake instead of the real InMemoryProductRepository; in Week 4 the service built its own ArrayList, so that was not possible.

(c) Swap test: moving to a database means writing one new class that implements ProductRepository; ProductService and ProductController would need no changes.
