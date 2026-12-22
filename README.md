# Catalog Service

## Lab 5: JPQL and JPA relationships

Runs on port 8081. Swagger: http://localhost:8081/swagger-ui/index.html

### Finding products

| Request | Returns |
|---|---|
| `GET /products/min-price?price=100` | Products costing 100 or more, cheapest first |
| `GET /products/by-category?name=Computers` | Products in that category, cheapest first |

### Creating a product

`POST /products` now needs the ID of a category that already exists:

```json
{
  "name": "Keyboard",
  "price": 79.99,
  "categoryId": 2
}
```

It returns 201 when the product is created, or 400 if the category is missing or doesn't exist.

### SQL JOIN and JPQL JOIN

SQL, run in the H2 console:

```sql
SELECT p.id, p.name, p.price, c.name AS category
FROM products p
JOIN categories c ON p.category_id = c.id
ORDER BY p.price ASC;
```

![SQL JOIN result in the H2 console](images/sql-join.png)

The same relationship in JPQL, used by `/products/by-category`:

```sql
SELECT p
FROM Product p
JOIN p.category c
WHERE LOWER(c.name) = LOWER(:categoryName)
ORDER BY p.price ASC
```

SQL joins the tables by matching `category_id` to `id`. JPQL joins through the `category` field in the `Product` class, and Hibernate turns it into SQL.
