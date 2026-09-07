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
   Regular Premium Business Clothing Electronics Credit Bank Digital
   Customer Customer Customer     │          │    Card Transfer Wallet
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
```

---

# 📂 Project Structure

```text
E_Commerce_Order_Processing_System/
│
├── 📁 src/
│   │
│   ├── 💳 BankTransferPayment.java
│   ├── 🏢 BusinessCustomer.java
│   ├── 👕 Clothing.java
│   ├── 💳 CreditCardPayment.java
│   ├── 👤 Customer.java
│   ├── 📱 DigitalWalletPayment.java
│   ├── 🖥️ ECommerceDemo.java
│   ├── 🛒 ECommerceSystem.java
│   ├── 💻 Electronics.java
│   ├── 💻 Laptop.java
│   ├── ▶️ Main.java
│   ├── 📦 Order.java
│   ├── 🧾 OrderItem.java
│   ├── 💳 PaymentMethod.java
│   ├── 💎 PremiumCustomer.java
│   ├── 🛍️ Product.java
│   ├── 👤 RegularCustomer.java
│   ├── 👕 Shirt.java
│   └── 📱 SmartPhone.java
│
├── 📄 .gitignore
│
└── 📖 README.md
```

---

# 🧩 Java Classes & Components

| # | Java File | Responsibility |
|---|---|---|
| 01 | `ECommerceSystem.java` | 🛒 Main e-commerce system functionality |
| 02 | `Customer.java` | 👤 Base customer representation |
| 03 | `RegularCustomer.java` | 👤 Represents regular customers |
| 04 | `PremiumCustomer.java` | 💎 Represents premium customers |
| 05 | `BusinessCustomer.java` | 🏢 Represents business customers |
| 06 | `Product.java` | 🛍️ Base product representation |
| 07 | `Clothing.java` | 👕 Represents clothing products |
| 08 | `Shirt.java` | 👔 Represents shirt products |
| 09 | `Electronics.java` | 💻 Represents electronic products |
| 10 | `Laptop.java` | 💻 Represents laptop products |
| 11 | `SmartPhone.java` | 📱 Represents smartphone products |
| 12 | `Order.java` | 📦 Represents customer orders |
| 13 | `OrderItem.java` | 🧾 Represents individual items within orders |
| 14 | `PaymentMethod.java` | 💳 Defines payment behaviour |
| 15 | `CreditCardPayment.java` | 💳 Handles credit card payments |
| 16 | `BankTransferPayment.java` | 🏦 Handles bank transfer payments |
| 17 | `DigitalWalletPayment.java` | 📱 Handles digital wallet payments |
| 18 | `ECommerceDemo.java` | 🖥️ Demonstrates system functionality |
| 19 | `Main.java` | ▶️ Program entry point |

---

# 🧠 Object-Oriented Programming Concepts

## 🔐 1. Encapsulation

Encapsulation allows object data to be protected inside classes and accessed through appropriate methods.

```java
class Product {

    private String name;
    private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
```

### ✅ Benefit

- Protects object data
- Controls access to attributes
- Improves maintainability
- Reduces unwanted modification
- Makes the system more secure and organized

---

# 🧱 2. Abstraction

The project uses abstraction to define common behaviours without requiring every class to expose its internal implementation.

```text
PaymentMethod
      │
      ├── CreditCardPayment
      ├── BankTransferPayment
      └── DigitalWalletPayment
```

The `PaymentMethod` concept represents the general behaviour of making a payment.

Different payment classes can then provide their own implementation.

---

# 🌳 3. Inheritance

Inheritance allows specialized classes to reuse common functionality from parent classes.

### Customer Hierarchy

```text
                    👤 Customer
                       │
          ┌────────────┼────────────┐
          │            │            │
          ▼            ▼            ▼
      Regular       Premium      Business
      Customer      Customer      Customer
```

---

# 🛍️ Product Inheritance

```text
                       🛍️ Product
                           │
                 ┌─────────┴─────────┐
                 │                   │
                 ▼                   ▼
             👕 Clothing         💻 Electronics
                 │                   │
                 ▼              ┌────┴────┐
              👔 Shirt           │         │
                                 ▼         ▼
                              Laptop   SmartPhone
```

---

# 💳 Payment Hierarchy

```text
                  💳 PaymentMethod
                         │
            ┌────────────┼────────────┐
            │            │            │
            ▼            ▼            ▼
      Credit Card    Bank Transfer   Digital Wallet
       Payment          Payment          Payment
```

This design makes it easier to add additional payment methods in the future.

---

# 🔄 4. Polymorphism

Polymorphism allows different objects to be treated through a common parent type while providing their own behaviour.

```text
                Customer
                   │
       ┌───────────┼───────────┐
       ▼           ▼           ▼
    Regular     Premium     Business
    Customer    Customer    Customer
```

Similarly:

```text
              PaymentMethod
                   │
       ┌───────────┼────────────┐
       ▼           ▼            ▼
   Credit Card  Bank Transfer  Digital Wallet
```

---

# 👤 Customer Management

The system supports multiple types of customers.

## 👤 Regular Customer

`RegularCustomer.java` represents a normal customer using the e-commerce platform.

```text
RegularCustomer
       │
       ├── Customer Information
       ├── Orders
       └── Purchases
```

## 💎 Premium Customer

`PremiumCustomer.java` represents customers who belong to a premium customer category.

```text
PremiumCustomer
       │
       ├── Customer Information
       ├── Orders
       └── Premium Features
```

## 🏢 Business Customer

`BusinessCustomer.java` represents customers purchasing products for business purposes.

```text
BusinessCustomer
       │
       ├── Business Information
       ├── Orders
       └── Purchases
```

---

# 🛍️ Product Management

The project models different products using a structured product hierarchy.

## 👕 Clothing

`Clothing.java` represents clothing-related products.

```text
        👕 Clothing
             │
             ▼
          👔 Shirt
```

## 👔 Shirt

`Shirt.java` represents a specific clothing product.

```text
Product
   │
   ▼
Clothing
   │
   ▼
Shirt
```

## 💻 Electronics

`Electronics.java` represents electronic products.

```text
          💻 Electronics
                │
        ┌───────┴────────┐
        │                │
        ▼                ▼
     Laptop         SmartPhone
```

## 💻 Laptop

`Laptop.java` represents a laptop product.

```text
Product
   │
   ▼
Electronics
   │
   ▼
Laptop
```

## 📱 SmartPhone

`SmartPhone.java` represents a smartphone product.

```text
Product
   │
   ▼
Electronics
   │
   ▼
SmartPhone
```

---

# 📦 Order Management

The `Order.java` class represents a customer's order.

An order can contain multiple order items.

```text
                 📦 ORDER
                    │
          ┌─────────┼─────────┐
          │         │         │
          ▼         ▼         ▼
      🧾 Item 1  🧾 Item 2  🧾 Item 3
          │         │         │
          ▼         ▼         ▼
       Shirt     Laptop    Smartphone
```

The order connects:

- 👤 Customer
- 🛍️ Products
- 🧾 Order Items
- 💰 Total amount
- 💳 Payment

---

# 🧾 OrderItem

`OrderItem.java` represents an individual product entry inside an order.

```text
Order
  │
  ├── OrderItem
  │      ├── Product
  │      ├── Quantity
  │      └── Price
  │
  ├── OrderItem
  │      ├── Product
  │      ├── Quantity
  │      └── Price
  │
  └── OrderItem
         ├── Product
         ├── Quantity
         └── Price
```

This structure allows one order to contain multiple products.

---

# 💳 Payment Processing

The project supports multiple payment methods.

```text
                       💳 PAYMENT
                           │
             ┌─────────────┼─────────────┐
             │             │             │
             ▼             ▼             ▼
       Credit Card    Bank Transfer   Digital Wallet
          💳              🏦               📱
```

### 💳 Credit Card Payment

`CreditCardPayment.java` represents payment processing using a credit card.

### 🏦 Bank Transfer Payment

`BankTransferPayment.java` represents payment using a bank transfer.

### 📱 Digital Wallet Payment

`DigitalWalletPayment.java` represents payment using a digital wallet.

---

# 🔗 Complete System Relationship

```text
                         🛒 E-COMMERCE SYSTEM
                                  │
                                  ▼
                             👤 CUSTOMER
                                  │
                   ┌──────────────┼──────────────┐
                   │              │              │
                   ▼              ▼              ▼
               Regular         Premium        Business
               Customer        Customer       Customer
                   │
                   │ creates
                   ▼
                              📦 ORDER
                                  │
                                  ▼
                           🧾 ORDER ITEMS
                                  │
                   ┌──────────────┼──────────────┐
                   │              │              │
                   ▼              ▼              ▼
                 👕 Shirt       💻 Laptop     📱 Smartphone
                   │              │              │
                   └──────────────┼──────────────┘
                                  │
                                  ▼
                              💰 TOTAL
                                  │
                                  ▼
                           💳 PAYMENT METHOD
                                  │
                   ┌──────────────┼──────────────┐
                   │              │              │
                   ▼              ▼              ▼
             Credit Card    Bank Transfer   Digital Wallet
```

---

# 🏛️ System Architecture

```text
┌──────────────────────────────────────────────────────┐
│            🛒 E-COMMERCE ORDER SYSTEM                │
├──────────────────────────────────────────────────────┤
│                                                      │
│  👤 CUSTOMER MANAGEMENT                              │
│  ├── Customer                                        │
│  ├── RegularCustomer                                 │
│  ├── PremiumCustomer                                 │
│  └── BusinessCustomer                                │
│                                                      │
│  🛍️ PRODUCT MANAGEMENT                               │
│  ├── Product                                         │
│  ├── Clothing                                        │
│  ├── Shirt                                           │
│  ├── Electronics                                     │
│  ├── Laptop                                          │
│  └── SmartPhone                                      │
│                                                      │
│  📦 ORDER MANAGEMENT                                  │
│  ├── Order                                           │
│  └── OrderItem                                       │
│                                                      │
│  💳 PAYMENT MANAGEMENT                                │
│  ├── PaymentMethod                                   │
│  ├── CreditCardPayment                               │
│  ├── BankTransferPayment                             │
│  └── DigitalWalletPayment                            │
│                                                      │
│  ⚙️ SYSTEM                                           │
│  ├── ECommerceSystem                                 │
│  ├── ECommerceDemo                                   │
│  └── Main                                            │
│                                                      │
└──────────────────────────────────────────────────────┘
```

---

# 🛠️ Technologies Used

| Technology | Usage |
|---|---|
| ☕ **Java** | Core programming language |
| 🧩 **OOP** | System design and modelling |
| 💡 **IntelliJ IDEA** | Development environment |
| 🐙 **Git** | Version control |
| 🐱 **GitHub** | Source code hosting |

---

# ▶️ How to Run

## 1️⃣ Clone the Repository

```bash
git clone https://github.com/AyeshKuruppu/E_Commerce_Order_Processing_System.git
```

## 2️⃣ Open the Project

Open the project using IntelliJ IDEA or another Java-compatible IDE.

## 3️⃣ Navigate to the Source Directory

```text
src/
```

## 4️⃣ Run the Main Program

Open:

```text
Main.java
```

and run the `main()` method.

You can also use:

```text
ECommerceDemo.java
```

to demonstrate the system functionality.

---

# 🧪 Example System Workflow

```text
1️⃣ Customer Registration
        │
        ▼
2️⃣ Select Customer Type
        │
        ▼
3️⃣ Browse Products
        │
        ▼
4️⃣ Select Product
        │
        ▼
5️⃣ Create Order
        │
        ▼
6️⃣ Add Order Items
        │
        ▼
7️⃣ Calculate Order Total
        │
        ▼
8️⃣ Select Payment Method
        │
        ▼
9️⃣ Process Payment
        │
        ▼
🔟 Complete Order
```

---

# 🧠 OOP Skills Demonstrated

- ☕ Java Classes
- 🔹 Objects
- 🔐 Encapsulation
- 🧱 Abstraction
- 🌳 Inheritance
- 🔄 Polymorphism
- 🔗 Class Relationships
- 📦 Object Composition
- 🧩 Interfaces / Abstract Behaviour
- 💳 Payment Abstraction
- 🛍️ Product Modelling
- 👤 Customer Modelling
- 📦 Order Processing
- 🧠 Real-world Object-Oriented Design

---

# 🎓 Academic Purpose

This project was developed as a practical application of **Object-Oriented Programming using Java**.

Rather than working only with simple programming examples, the project demonstrates how OOP concepts can be combined to design a realistic e-commerce system.

```text
Java Fundamentals
       │
       ▼
Classes & Objects
       │
       ▼
Encapsulation
       │
       ▼
Inheritance
       │
       ▼
Abstraction
       │
       ▼
Polymorphism
       │
       ▼
Class Relationships
       │
       ▼
E-Commerce Domain Modelling
       │
       ▼
🛒 Order Processing System
       │
       ▼
🚀 Stronger Java & OOP Development Skills
```

---

# 🚀 Future Improvements

### 🔐 Authentication

- Customer login
- Admin login
- Password management
- Role-based access

### 🗄️ Database

- MySQL integration
- Customer database
- Product database
- Order database
- Payment records

### 🖥️ Graphical User Interface

A JavaFX or web-based interface could be added.

### 🛒 Shopping Cart

- Add to cart
- Remove from cart
- Update quantity
- Calculate subtotal
- Calculate total

### 📦 Inventory Management

- Product stock
- Stock updates
- Low-stock notifications
- Product availability

### 💳 Additional Payment Methods

- PayPal
- Mobile payments
- QR payments
- Other online payment gateways

### 📊 Reporting

- Sales reports
- Customer reports
- Product reports
- Order reports
- Payment reports

---

# 📈 Learning Journey

```text
☕ Java Fundamentals
        │
        ▼
📦 Classes & Objects
        │
        ▼
🔐 Encapsulation
        │
        ▼
🌳 Inheritance
        │
        ▼
🧱 Abstraction
        │
        ▼
🔄 Polymorphism
        │
        ▼
🔗 Class Relationships
        │
        ▼
👤 Customer Management
        │
        ▼
🛍️ Product Management
        │
        ▼
📦 Order Processing
        │
        ▼
💳 Payment Processing
        │
        ▼
🛒 E-Commerce Order Processing System
        │
        ▼
🚀 Stronger Java & OOP Development Skills
```

---

# 📚 Key Takeaways

> **A real-world software system can be divided into multiple objects, where each object has its own responsibilities and interacts with other objects to complete the overall system.**

```text
Customer
   +
Product
   +
Order
   +
OrderItem
   +
Payment
   =
🛒 E-Commerce Order Processing System
```

---

# 👨‍💻 Author

<div align="center">

# **Ayesh Kuruppu**

🎓 B.Sc. Information Technology Student

☕ Java Developer

💻 IT Enthusiast

🧩 Object-Oriented Programming Learner

<br>

[![GitHub](https://img.shields.io/badge/GitHub-AyeshKuruppu-181717?style=for-the-badge&logo=github)](https://github.com/AyeshKuruppu)

</div>

---

# ⭐ Support the Project

If you find this project useful:

⭐ **Star the repository**

🍴 **Fork the repository**

📚 **Use it for learning and academic revision**

💡 **Feel free to improve and extend the system**

---

<div align="center">

### 🛒 Build. Code. Learn. Improve. 🚀

**Made with ☕ Java & ❤️**

</div>
