### Rent Read - Book Rental System

A simple RESTful API service built with **Spring Boot** to manage an online book rental system.

The system supports  **user signup/login** ,  **role-based access (Admin/User)** , and **book rentals** with persistence in  **MySQL** .

#### Features

* **Authentication & Authorization** using Basic Auth
* **User Roles** :

  * **Admin** → manage books (add/update/remove)
  * **User** → rent and return books
* **Endpoints** :

  * Signup(User/Admin)
  * Login
  * Create a book (Admin only)
  * Rent a book
  * Return a book
  * View Available books

  #### Tech Stack
* Java 17
* Spring Boot 3.x
* Spring Security
* Spring Data JPA
* MySQL
* ModelMapper
* JUnit + Mockito
