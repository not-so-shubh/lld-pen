# 🖊️ Pen System Design (SOLID Principles)

## 📌 Overview

This project demonstrates the implementation of **SOLID principles** using a simple Pen system.
It models different types of pens and inks using **clean architecture, Strategy pattern, and Factory pattern**.

The goal is to build a system that is:

* Easy to extend
* Loosely coupled
* Maintainable and scalable

---

## 🧱 Design Patterns Used

### 🔹 Strategy Pattern

Used to define interchangeable behaviors:

* `InkWriteBehavior` → how ink writes
* `PenTypeBehavior` → how pen operates (click/cap)

### 🔹 Factory Pattern

* `PenFactory` creates `Pen` objects based on input configuration
* Encapsulates object creation logic

---

## ⚙️ Project Structure

```
Pen
├── behaviors
│   ├── InkWriteBehavior.java
│   ├── PenTypeBehavior.java
│   ├── BallpointInk.java
│   ├── GelInk.java
│   ├── FountainInk.java
│   ├── ClickingPenBehavior.java
│   ├── CappedPenBehavior.java
│
├── core
│   ├── Pen.java
│   ├── BasicPen.java
│
├── factory
│   ├── PenFactory.java
│   ├── PenCreation.java
│
├── enums
│   ├── InkType.java
│   ├── PenType.java
│
└── Main.java
```

---

## 🚀 Example Usage

```java
PenCreation request = new PenCreation(PenType.CLICK, InkType.BALLPOINT, "blue");

Pen pen = PenFactory.createPen(request);

pen.write();
```

---

## 🧠 SOLID Principles Applied

### 1. Single Responsibility Principle (SRP)

Each class has a single responsibility:

* `InkWriteBehavior` → writing logic
* `PenTypeBehavior` → pen mechanism
* `PenFactory` → object creation

---

### 2. Open/Closed Principle (OCP)

The system is open for extension but closed for modification:

* Add new ink types without changing existing code
* Add new pen types without modifying core classes

---

### 3. Liskov Substitution Principle (LSP)

All implementations of:

* `InkWriteBehavior`
* `PenTypeBehavior`

can be used interchangeably without breaking functionality.

---

### 4. Interface Segregation Principle (ISP)

Interfaces are small and specific:

* No class is forced to implement unused methods

---

### 5. Dependency Inversion Principle (DIP)

High-level modules (`Pen`) depend on abstractions:

* Uses `InkWriteBehavior` instead of concrete ink classes
* Uses `PenTypeBehavior` instead of concrete pen types

---

## ✅ Key Benefits

* 🔧 Easy to extend (add new ink or pen types)
* 🔄 Low coupling between components
* 🧩 High modularity
* 📈 Scalable design

---

## 📌 Future Improvements

* Add validation in `PenCreation`
* Support more pen features (grip, refill system, tip size)
* Improve naming consistency (`GelInk`, `ClickingPenBehavior`, etc.)
* Add unit tests

---

## 🏁 Conclusion

This project showcases how applying SOLID principles with design patterns leads to a **clean, flexible, and maintainable system**.
It serves as a strong foundation for building more complex object-oriented designs.

---
