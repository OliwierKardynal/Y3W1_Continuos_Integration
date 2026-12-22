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


**2. Why does ProductServiceTest mock two repositories?**


**3. Why would an HTTP 200 assertion alone be insufficient for the minimum-price endpoint?**


**4. Why does the unknown-category test verify that save() is never called?**


**5. Would these tests detect an incorrect JPQL JOIN in ProductRepository? What type of test would be needed?**

