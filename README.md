# LLD Learning - Java

Low Level Design concepts and patterns implemented in Java.

## Topics Covered

### 1. OOPs Recap
- **Abstraction** - Abstract classes, concrete implementations (Shape → Rectangle, Circle)

### 2. UML Basics
- **Association** - Teacher and Student relationship
- **Aggregation** - Department has Students (weak ownership)
- **Composition** - Car owns Engine (strong ownership)
- **Inheritance** - Dog extends Animal

### 3. SOLID Principles
- **3.1 Single Responsibility Principle (SRP)** - User vs UserRepository separation
- **3.2 Open/Closed Principle (OCP)** - PaymentMethod abstraction for extensibility
- **3.3 Liskov Substitution Principle (LSP)** - Account hierarchy with WithdrawableAccount
- **3.4 Interface Segregation Principle (ISP)** - Workable and Eatable interfaces
- **3.5 Dependency Inversion Principle (DIP)** - NotificationChannel abstraction

## How to Run

Each `.java` file can be compiled and run individually:

```bash
# Navigate to the directory containing the Java file
javac FileName.java
java FileName
```

For multi-file examples (like SRP Good Example or DIP Good Example), compile all files in the directory together:

```bash
javac *.java
java Main
```

