# 🎓 Student Management App (Hibernate)

A Java console/ORM-based application that manages **student records** using **Hibernate** as the ORM framework.

This project demonstrates how to perform **CRUD (Create, Read, Update, Delete)** operations on a database using **Hibernate ORM** with clean object-relational mapping. Hibernate takes care of mapping Java classes to database tables and simplifies data persistence.

---

## 🧰 Tech Stack

- **Java** – core application language  
- **Hibernate ORM (JPA)** – persistence framework  
- **MySQL / Any SQL database** – for storing student data  
- **Maven** – build & dependency management

---

## 🚀 Project Overview

This application helps you:

✔️ Insert new student records into a database  
✔️ Read and display existing students  
✔️ Update student information  
✔️ Delete student records  

Hibernate manages the SQL and database interactions under the hood, letting you work just with Java objects.

---

🛠 Prerequisites

Make sure your system has:

JDK 11+

Maven

A running MySQL database (or another supported SQL database)

🏃 How to Run

Clone the repository:

git clone https://github.com/Abhijeeth0010/Student-Managemet-App-Hibernate.git

Navigate into the project folder:

cd Student-Managemet-App-Hibernate

Update your database credentials in:

src/main/resources/hibernate.cfg.xml

Set your:

database URL

username

password

Build & run the project using Maven:

mvn clean install
mvn exec:java

The application will start and allow CRUD interactions via the console or your configured UI.

🧠 What You’ll Learn

This project is a great example for:

✨ Core Hibernate configuration & mappings
✨ Using SessionFactory & Session objects
✨ Performing basic CRUD operations without writing raw SQL
✨ Translating Java objects to database tables
✨ How ORMs simplify persistence layer logic

📦 MVC / DAO Patterns

Although this project uses Hibernate directly, you can easily extend it to follow modern layered patterns like:

📌 DAO (Data Access Object)
📌 Service layer abstraction
📌 MVC with a UI frontend
📌 REST APIs with Spring Boot + Hibernate

These patterns help scale the app cleanly as requirements grow.

📄 License

This repository is free to use, modify, and share.


---
