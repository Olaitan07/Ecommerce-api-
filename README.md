 📦 E-Commerce Backend (Spring Boot)

A simple e-commerce backend application built with **Spring Boot**.
It supports user management, product management, cart operations, and order placement.

---

## 🚀 Features

* User management
* Product management
* Add products to cart
* Remove products from cart
* View cart items
* Place orders from cart
* Order and order item management
* RESTful APIs

---

## 🛠️ Tech Stack

* **Java 17+**
* **Spring Boot**
* **Spring Data JPA**
* **Hibernate**
* **Maven**
* **Lombok**

---

## 📂 Project Structure

```
src/main/java/ecommerce
├── controllers
│   ├── CartController
│   ├── OrderController
│   ├── ProductController
│   └── UserController
│
├── data
│   ├── models
│   │   ├── User
│   │   ├── Product
│   │   ├── CartItem
│   │   ├── Order
│   │   ├── OrderItem
│   │   └── OrderStatus
│   │
│   └── repositories
│       ├── UserRepository
│       ├── ProductRepository
│       ├── CartItemRepository
│       └── OrderRepository
│
├── dto
│   ├── CartItemRequest
│   ├── CartItemResponseDTO
│   ├── OrderItemDTO
│   ├── OrderResponse
│   └── ProductRequest
│
└── services
    ├── CartItemService
    ├── OrderService
    └── UserService
```

## ▶️ Running the Application

### Using IntelliJ

1. Open the project
2. Run `EcomApplication`
3. Application starts on:

```
http://localhost:8080
```

### Using Maven

```bash
mvn spring-boot:run
```

---

## 📬 API Examples

### Add product to cart

```
POST /api/v1/cart/{userId}
```

Body:

```json
{
  "productId": 1,
  "quantity": 2
}
```

---

### Get cart items

```
GET /api/v1/cart?userId=1
```

---

### Remove product from cart

```
DELETE /api/v1/cart/remove?userId=1&productId=1
```

---

### Place order

```
POST /api/v1/orders/place?userId=1
```

---

## ✅ HTTP Status Codes

* `200 OK` – Successful request
* `201 Created` – Resource created
* `204 No Content` – Successful delete
* `400 Bad Request` – Invalid input
* `404 Not Found` – Resource not found

---

## 🧪 Testing

You can test the APIs using:

* **Postman**



