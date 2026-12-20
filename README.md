## Spring Core Learning Project

### Project Description

A Java application developed to practise Spring Framework concepts through a Wallet management example.

The project demonstrates how Spring helps manage Java objects and their dependencies using Inversion of Control (IoC) and Dependency Injection (DI).

### Technologies Used

- Java 25
- Maven
- Spring Framework 7.1.0
- JUnit 5
- Git and GitHub
- GitHub Actions

### Features Implemented

#### 1. Wallet Model
- Represents a wallet with an ID, owner and balance.
- Supports depositing money.
- Validates deposit amounts.

#### 2. Wallet DAO Layer
- Defines wallet data access operations through `WalletDao`.
- Implements in-memory storage using `HashMap`.

#### 3. Wallet Service Layer
- Implements wallet business operations.
- Uses constructor-based dependency injection.
- Supports wallet creation, retrieval and deposits.

#### 4. Spring IoC Configuration
- Uses Java-based configuration with `@Configuration`.
- Registers beans using `@Bean`.
- Uses `AnnotationConfigApplicationContext` to start the Spring container.
- Retrieves managed objects using `getBean()`.
- Demonstrates constructor dependency injection.
- Demonstrates the default singleton bean scope.

### Project Structure

```text
src/
├── main/
│   └── java/
│       └── se/lexicon/wallet/
│           ├── config/
│           │   └── AppConfig.java
│           ├── dao/
│           ├── model/
│           ├── service/
│           └── Main.java
└── test/
    └── java/
        └── se/lexicon/wallet/
            ├── config/
            │   └── SpringContextTest.java
            └── service/
                └── WalletServiceTest.java
```

### Running the Application

Run the application from IntelliJ IDEA by executing `Main.java`.

Expected output:

```text
Wallet Balance: 150.0
```

### Running Tests

Execute the following Maven command:

```bash
mvn clean verify
```

The tests cover wallet service operations, Spring bean registration and singleton bean behaviour.

### Spring Concepts Practised

- Inversion of Control (IoC)
- Dependency Injection (DI)
- Spring Beans
- ApplicationContext
- Java-based Spring Configuration
- Singleton Bean Scope