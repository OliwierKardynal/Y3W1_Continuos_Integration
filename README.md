# Catalog Service

## Lab 9: Mockito and MockMvc

### Running the tests

In IntelliJ, click the green arrow beside `ProductServiceTest` or `ProductControllerTest`.

To run every test from the terminal:

```
.\mvnw.cmd test
```

### Reflection questions

**1. What is the difference between @Mock and @MockitoBean?**

@Mock makes a fake object with Mockito only, without starting Spring. I used it in ProductServiceTest. @MockitoBean puts the fake into Spring in place of the real bean, so the controller gets it in ProductControllerTest.

**2. Why does ProductServiceTest mock two repositories?**

ProductService needs both of them in its constructor. createProduct uses CategoryRepository to find the category and ProductRepository to save the product. Mocking both means the test doesn't need a database.

**3. Why would an HTTP 200 assertion alone be insufficient for the minimum-price endpoint?**

A 200 only shows that the request worked. The list could still be empty or have the wrong products in it, so the test also checks the JSON and the price passed to the service.

**4. Why does the unknown-category test verify that save() is never called?**

To make sure a product with an invalid category is never stored. Checking the exception alone wouldn't prove that nothing was saved before it was thrown.

**5. Would these tests detect an incorrect JPQL JOIN in ProductRepository? What type of test would be needed?**

No, because the repository is mocked, so the real query never runs. It would need a JPA integration test that runs the query against a real database such as H2.
