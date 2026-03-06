# Mini Store - Spring Boot + Thymeleaf

A simple web application that simulates an online store.  
Users can view products, add them to a shopping cart, and complete a purchase.
This project demonstrates a layered architecture following SOLID principles, making the code clean, maintainable, and easy to understand.

This project was built using **Spring Boot**, **Spring MVC**, **Thymeleaf**, and **Hibernate/JPA** as a learning project for backend development.

---

## Architecture
Controller → Service → Repository → Database

## Features

- View product catalog
- Add products to shopping cart
- View shopping cart
- Calculate total purchase amount
- Confirm purchase and generate a sale
- Create new products

---

##  Technologies Used

- Java 17+
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Thymeleaf
- Lombok
- Maven
- MySQL / H2 (depending on configuration)

---

## Example Workflow
* User enters the catalog
* ↓
* Adds product to cart
* ↓
* Views cart
* ↓
* Confirms purchase
* ↓
* Sale record is created

