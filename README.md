# Spring Core Learning Project

## Project Description

A Java application developed to practise Spring Framework concepts through a Wallet management example.

The project demonstrates how Spring helps manage Java objects and their dependencies using Inversion of Control (IoC), Dependency Injection (DI), Java-based configuration, and component scanning.

## Technologies Used

- Java 25
- Maven
- Spring Framework 7.1.0
- JUnit 5
- Git and GitHub
- GitHub Actions

## Features Implemented

### 1. Wallet Model

- Represents a wallet with an ID, owner, and balance.
- Supports depositing money.
- Validates deposit amounts.

### 2. Wallet DAO Layer

- Defines wallet data access operations through `WalletDao`.
- Implements in-memory storage using `HashMap`.
- Provides operations to save and find wallets by ID.
- Uses `Optional` to represent wallets that may not exist.

### 3. Wallet Service Layer

- Implements wallet business operations through `WalletService`.
- Uses constructor-based dependency injection to receive the DAO dependency.
- Supports wallet creation, retrieval, and deposits.
- Handles attempts to deposit money into a wallet that does not exist.

### 4. Spring IoC Configuration

- Uses Java-based configuration with `@Configuration`.
- Initially registers beans explicitly using `@Bean`.
- Uses `AnnotationConfigApplicationContext` to start the Spring container.
- Retrieves managed objects using `getBean()`.
- Demonstrates constructor dependency injection.
- Demonstrates the default singleton bean scope.

### 5. Spring Component Scanning

- Uses `@ComponentScan` to scan the `se.lexicon.wallet` package.
- Uses `@Repository` to identify and register `WalletDaoImpl` as a Spring bean.
- Uses `@Service` to identify and register `WalletServiceImpl` as a Spring bean.
- Allows Spring to discover and register components automatically.
- Removes the need for explicit `@Bean` methods for the DAO and service implementations.
- Demonstrates automatic constructor injection of `WalletDao` into `WalletServiceImpl`.

### 6. Spring Bean Scopes

Demonstrates the two fundamental Spring bean scopes:

- **Singleton Scope:** Spring creates one shared bean instance per bean definition within the application context. This is the default scope.
- **Prototype Scope:** Spring creates a new bean instance every time the bean is requested from the application context.

**Implementation:**
- `SingletonDemo` – A component using the default singleton scope.
- `PrototypeDemo` – A component configured with `@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)`.

**Tests:**
- `SingletonScopeTest` – Verifies that repeated requests return the same object instance using `assertSame()`.
- `PrototypeScopeTest` – Verifies that repeated requests return different object instances using `assertNotSame()`.

**Spring Concepts Practised:**
- Default singleton scope.
- Prototype scope.
- `@Scope` annotation.
- Bean instance management and lifecycle differences.

### 7. Spring Bean Lifecycle

Demonstrates how Spring manages bean initialization and destruction.

**Implemented concepts:**
- `@PostConstruct`: Executes initialization logic after dependency injection.
- `@PreDestroy`: Executes cleanup logic before a managed bean is destroyed.
- `AnnotationConfigApplicationContext`: Manages the Spring application context.
- `try-with-resources`: Ensures the Spring context is closed automatically.
- Jakarta Annotations API: Provides the lifecycle annotations.

**Implementation:**
- `BeanLifecycleDemo`: Demonstrates initialization and destruction callbacks.
- `BeanLifecycleTest`: Verifies bean initialization and destruction using JUnit assertions.

**Dependency added:**
- `jakarta.annotation:jakarta.annotation-api:3.0.0`

**Verification:**
- `mvn clean verify`
- 8 tests passed, 0 failures, 0 errors, 0 skipped.

### 8. Spring Bean Profiles

Demonstrates how Spring registers beans based on active application profiles.

**Implemented concepts:**
- `@Profile("dev")`: Registers a bean only when the development profile is active.
- `@Profile("prod")`: Registers a bean only when the production profile is active.
- `setActiveProfiles()`: Activates one or multiple Spring profiles.
- `AnnotationConfigApplicationContext`: Creates and manages the Spring application context.
- `getBeansOfType()`: Retrieves all registered beans of a specified type.

**Implementation:**
- `DevelopmentNotificationService`: Development-specific notification implementation.
- `ProductionNotificationService`: Production-specific notification implementation.
- `NotificationProfileTest`: Tests development, production, and multiple active profiles.

**Verification:**
- `mvn clean verify`
- 11 tests passed, 0 failures, 0 errors, 0 skipped.

### 9. Spring Bean Configuration

This section demonstrates two approaches to configuring Spring beans: Java-based configuration and annotation-based component scanning.

#### Java-Based Configuration

Implemented using `JavaAppConfig.java`.

- `@Configuration` identifies the configuration class.
- `@Bean` explicitly registers objects in the Spring IoC container.
- Dependencies are provided through constructor injection.
- DAO and service beans are configured explicitly.

#### Annotation-Based Configuration

Implemented using `AnnotationAppConfig.java`.

- `@Configuration` identifies the configuration class.
- `@ComponentScan` enables automatic component discovery.
- `@Repository`, `@Service`, and `@Component` identify Spring-managed components.
- `excludeFilters` prevents `JavaAppConfig` from being discovered during component scanning, avoiding duplicate bean definitions.

#### Key Concepts Learned

- Java-based Spring configuration.
- Annotation-based Spring configuration.
- Explicit bean registration using `@Bean`.
- Automatic component discovery using `@ComponentScan`.
- Constructor-based dependency injection.
- Avoiding duplicate bean definitions.

#### Verification

- Maven command: `mvn clean verify`
- Tests run: 11
- Failures: 0
- Errors: 0
- Build result: SUCCESS

## Project Structure

```text
spring-core-learning/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── se/
│   │   │       └── lexicon/
│   │   │           └── wallet/
│   │   │               ├── config/
│   │   │               │   └── AppConfig.java
│   │   │               ├── dao/
│   │   │               │   ├── WalletDao.java
│   │   │               │   └── WalletDaoImpl.java
│   │   │               ├── model/
│   │   │               │   └── Wallet.java
│   │   │               ├── service/
│   │   │               │   ├── WalletService.java
│   │   │               │   └── WalletServiceImpl.java
│   │   │               └── Main.java
│   │   └── resources/
│   └── test/
│       └── java/
│           └── se/
│               └── lexicon/
│                   └── wallet/
│                       ├── config/
│                       │   └── SpringContextTest.java
│                       └── service/
│                           └── WalletServiceTest.java
├── .github/
│   └── workflows/
│       └── maven.yml
├── .gitignore
├── pom.xml
└── README.md
```

## Running the Application

Run the application from IntelliJ IDEA by executing `Main.java`.

The application creates a Spring application context, retrieves the `WalletService` bean, creates a wallet, and deposits money into it.

Expected output:

```text
Wallet Balance: 150.0
```

## Running Tests

Execute the following Maven command from the project root directory:

```bash
mvn clean verify
```

The tests cover:

- Wallet creation and retrieval.
- Wallet deposit operations.
- Exception handling when a wallet does not exist.
- Spring bean registration.
- Singleton bean behaviour.

## Spring Concepts Practised

- Inversion of Control (IoC)
- Dependency Injection (DI)
- Spring Beans
- ApplicationContext
- Java-based Spring Configuration
- `@Configuration`
- `@Bean`
- `@ComponentScan`
- `@Repository`
- `@Service`
- Constructor Injection
- Singleton Bean Scope
- Component Scanning

## Build and Continuous Integration

The project uses GitHub Actions to automate Maven build verification.

The workflow executes:

```bash
mvn clean verify
```

This helps ensure that the project compiles successfully and that automated tests pass when changes are pushed to GitHub or submitted through a pull request.

## Learning Objectives

The main objective of this project is to develop a practical understanding of Spring Framework fundamentals by implementing a Wallet management application step by step.

The project will gradually expand as additional Spring Core and Spring Boot concepts are introduced and practised.