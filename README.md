# 🛒 E-Commerce Order Processing System

<div align="center">

# 🛍️ Java-Based E-Commerce Order Processing System

**A practical Object-Oriented Programming project designed to simulate customers, products, orders, payments, and e-commerce order processing using Java.**

<br>

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

![OOP](https://img.shields.io/badge/Object--Oriented%20Programming-OOP-6C5CE7?style=for-the-badge)

![IntelliJ IDEA](https://img.shields.io/badge/IDE-IntelliJ%20IDEA-000000?style=for-the-badge&logo=intellij-idea&logoColor=white)

![Git](https://img.shields.io/badge/Git-Version%20Control-F05032?style=for-the-badge&logo=git&logoColor=white)

![GitHub](https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white)

</div>

---

## 📌 About the Project

The **E-Commerce Order Processing System** is a Java-based academic project created to demonstrate how **Object-Oriented Programming (OOP)** concepts can be applied to a real-world online shopping environment.

The system models important e-commerce components such as:

- 👤 Customers
- 🛍️ Products
- 👕 Clothing
- 👔 Shirts
- 📱 Smartphones
- 💻 Laptops
- 📦 Orders
- 🧾 Order Items
- 💳 Payment Methods
- 💰 Credit Card Payments
- 🏦 Bank Transfer Payments
- 📱 Digital Wallet Payments
- ⭐ Regular Customers
- 💎 Premium Customers
- 🏢 Business Customers

The project demonstrates how multiple Java classes can interact with each other to simulate the complete process of creating an order, adding products, selecting a payment method, and processing the order.

---

# 🎯 Main Objectives

The main objectives of this project are:

- 🛒 Build a simple e-commerce order processing system
- 🧩 Apply Object-Oriented Programming principles
- 👤 Model different types of customers
- 📦 Represent products and product categories
- 🧾 Create and manage customer orders
- 💳 Support different payment methods
- 💰 Demonstrate payment processing
- 🏷️ Model different customer categories
- 👕 Represent clothing and shirt products
- 💻 Represent electronic products
- 📱 Represent smartphones
- 🧠 Practice abstraction, encapsulation, inheritance and polymorphism
- 🔗 Understand relationships between multiple Java classes
- 💻 Improve Java programming and problem-solving skills

---

# 🏗️ System Overview

```text
                         🛒 E-COMMERCE SYSTEM
                                  │
             ┌────────────────────┼────────────────────┐
             │                    │                    │
             ▼                    ▼                    ▼
        👤 CUSTOMERS          🛍️ PRODUCTS          💳 PAYMENTS
             │                    │                    │
      ┌──────┼──────┐       ┌─────┼─────┐       ┌────┼────┐
      │      │      │       │     │     │       │    │    │
      ▼      ▼      ▼       ▼     ▼     ▼       ▼    ▼    ▼
   Regular Premium Business Clothing Electronics   Credit Bank Digital
   Customer Customer Customer     │          │      Card Transfer Wallet
                                  │          │
                                  ▼          ▼
                               Shirt     Laptop
                                          Smartphone

                                  │
                                  ▼
                              📦 ORDER
                                  │
                                  ▼
                            🧾 ORDER ITEM
                                  │
                                  ▼
                           💰 TOTAL AMOUNT
                                  │
                                  ▼
                          💳 PAYMENT PROCESS
