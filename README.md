# Low-Level Design (LLD) - Design Patterns in Java

This repository contains clean, modular, and well-structured Java implementations of various classic **Software Design Patterns**. These patterns represent industry-standard solutions to common software design problems encountered during Low-Level Design (LLD) interviews and real-world system development.

---

## 📂 Table of Contents
1. [Creational Patterns](#creational-patterns)
   - [Singleton Design Pattern](#1-singleton-design-pattern)
   - [Factory Design Pattern](#2-factory-design-pattern)
   - [Builder Design Pattern](#3-builder-design-pattern)
2. [Structural Patterns](#structural-patterns)
   - [Adapter Design Pattern](#4-adapter-design-pattern)
   - [Facade Design Pattern](#5-facade-design-pattern)
   - [Proxy Design Pattern](#6-proxy-design-pattern)
3. [Behavioral Patterns](#behavioral-patterns)
   - [Strategy Design Pattern](#7-strategy-design-pattern)
   - [Chain of Responsibility Pattern](#8-chain-of-responsibility-pattern)
4. [How to Run](#how-to-run)

---

## Creational Patterns

### 1. Singleton Design Pattern
* **Purpose**: Ensures that a class has only one instance and provides a global point of access to it.
* **Implementation Details**: Uses a thread-safe implementation with double-checked locking or helper classes to prevent multiple instantiation across threads.
* **Key Files**:
  - [`DBConnection.java`](file:///c:/Games/Design%20Patterns/src/Singleton_Design_Pattern/DBConnection.java): The thread-safe Singleton class managing database connection instances.
  - [`Main.java`](file:///c:/Games/Design%20Patterns/src/Singleton_Design_Pattern/Main.java): Demonstates concurrent access testing via multiple threads.

### 2. Factory Design Pattern
* **Purpose**: Defines an interface for creating an object, but lets subclasses decide which class to instantiate.
* **Implementation Details**: A `NotificationFactory` instantiates either `SMS` or `Email` notifications based on the input type.
* **Key Files**:
  - [`Notification.java`](file:///c:/Games/Design%20Patterns/src/Factory_Design_Pattern/Notification.java): Common interface for notifications.
  - [`SMS.java`](file:///c:/Games/Design%20Patterns/src/Factory_Design_Pattern/SMS.java) & [`Email.java`](file:///c:/Games/Design%20Patterns/src/Factory_Design_Pattern/Email.java): Concrete notification types.
  - [`NotificationFactory.java`](file:///c:/Games/Design%20Patterns/src/Factory_Design_Pattern/NotificationFactory.java): Factory class mapping string types to concrete notifications.

### 3. Builder Design Pattern
* **Purpose**: Separates the construction of a complex object from its representation so that the same construction process can create different representations.
* **Implementation Details**: Simplifies building an `Email` object step-by-step using method chaining on `EmailBuilder`, making parameters readable and optional.
* **Key Files**:
  - [`Email.java`](file:///c:/Games/Design%20Patterns/src/Builder_Design_Pattern/Email.java): The target complex object containing fields like `to`, `subject`, `cc`, `bcc`, `attachments`.
  - [`EmailBuilder.java`](file:///c:/Games/Design%20Patterns/src/Builder_Design_Pattern/EmailBuilder.java): Builder utility containing fluent setters.

---

## Structural Patterns

### 4. Adapter Design Pattern
* **Purpose**: Allows incompatible interfaces to work together. It wraps an existing class with a new interface.
* **Implementation Details**: Adapts third-party payment gateways (like RazorPay and Stripe) to conform to a uniform `PaymentProcessor` interface.
* **Key Files**:
  - [`PaymentProcessor.java`](file:///c:/Games/Design%20Patterns/src/Adapter_Design_Pattern/PaymentProcessor.java): Target interface used by the client.
  - [`RazorPayAdapter.java`](file:///c:/Games/Design%20Patterns/src/Adapter_Design_Pattern/RazorPayAdapter.java) & [`StripeAdapter.java`](file:///c:/Games/Design%20Patterns/src/Adapter_Design_Pattern/StripeAdapter.java): Adapters delegating generic client calls to respective vendor APIs.

### 5. Facade Design Pattern
* **Purpose**: Provides a simplified interface to a complex subsystem.
* **Implementation Details**: Conceptually demonstrates how internal processes (like verifying accounts, checking funds, and sending notifications) can be simplified for a client.
* **Key Files**:
  - [`Account.java`](file:///c:/Games/Design%20Patterns/src/Facade_Design_Pattern/Account.java), [`Funds.java`](file:///c:/Games/Design%20Patterns/src/Facade_Design_Pattern/Funds.java), [`Notification.java`](file:///c:/Games/Design%20Patterns/src/Facade_Design_Pattern/Notification.java): Subsystems containing complex business workflows.

### 6. Proxy Design Pattern
* **Purpose**: Provides a placeholder or surrogate for another object to control access, perform validation, or lazy initialize.
* **Implementation Details**: Implements Role-Based Access Control (RBAC). `UserServiceProxy` intercepts calls to the underlying `UserServiceImpl` and validates if the requesting User has the appropriate privileges (e.g. `ADMIN`).
* **Key Files**:
  - [`UserService.java`](file:///c:/Games/Design%20Patterns/src/proxy/UserService.java): Service interface.
  - [`UserServiceProxy.java`](file:///c:/Games/Design%20Patterns/src/proxy/UserServiceProxy.java): Proxy layer enforcing permissions checks.

---

## Behavioral Patterns

### 7. Strategy Design Pattern
* **Purpose**: Defines a family of algorithms, encapsulates each one, and makes them interchangeable.
* **Implementation Details**: Dynamically switches the payment strategy (Credit Card, Debit Card, or UPI) at runtime based on user input.
* **Key Files**:
  - [`PaymentStrategy.java`](file:///c:/Games/Design%20Patterns/src/strategy/PaymentStrategy.java): Strategy interface.
  - [`CCPayment.java`](file:///c:/Games/Design%20Patterns/src/strategy/CCPayment.java), [`DCPayment.java`](file:///c:/Games/Design%20Patterns/src/strategy/DCPayment.java), [`UPIPayment.java`](file:///c:/Games/Design%20Patterns/src/strategy/UPIPayment.java): Concrete strategies.

### 8. Chain of Responsibility Pattern
* **Purpose**: Passes a request along a chain of handlers. Upon receiving a request, each handler decides either to process the request or to pass it to the next handler in the chain.
* **Implementation Details**: Implements customer support ticket routing (`BASIC`, `TECHNICAL`, `BILLING`, `HIGH_PRIORITY`) through four levels of support handlers.
* **Key Files**:
  - [`SupportHandler.java`](file:///c:/Games/Design%20Patterns/src/Chain_of_Responsibility_Pattern/Main/SupportHandler.java): The abstract handler in the chain.
  - [`LevelOneSupport.java`](file:///c:/Games/Design%20Patterns/src/Chain_of_Responsibility_Pattern/Main/LevelOneSupport.java), [`LevelTwoSupport.java`](file:///c:/Games/Design%20Patterns/src/Chain_of_Responsibility_Pattern/Main/LevelTwoSupport.java), etc.: Concrete handlers.

---

## 🛠️ How to Run

1. Clone this repository:
   ```bash
   git clone https://github.com/Rohith84/LLD-Design-Patterns.git
   cd LLD-Design-Patterns
   ```
2. Compile the Java files (e.g., compile the Strategy Pattern):
   ```bash
   javac -d bin src/strategy/*.java
   ```
3. Run the compiled classes:
   ```bash
   java -cp bin strategy.Main
   ```
