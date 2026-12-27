# Spring Learning Repository

## Project Description

This repository collects independent Maven applications for learning Spring Framework and Spring Boot through progressively larger practical projects. Each application has its own build and dependencies; there is no parent multi-module Maven project.

The completed Spring Core Wallet application demonstrates how Spring manages Java objects and dependencies using Inversion of Control (IoC), Dependency Injection (DI), Java-based configuration, component scanning, bean lifecycle management, and externalized configuration.

## Technologies Used

- **Phase 1 – Spring Core: Wallet:** Java 25, Maven, Spring Framework 7.1.0, JUnit 5.
- **Phase 2 – Spring Boot: User Profile:** Planned; technologies and dependencies will be selected when implementation begins.
- **Phase 3 – Spring Boot: Event Management:** Planned; technologies and dependencies will be selected when implementation begins.
- Git and GitHub; GitHub Actions for Wallet build verification.

## Learning Phases

### Phase 1: Spring Core – Wallet — Completed

The Wallet project is an in-memory wallet application. Its learning work covers the model, DAO and service layers, dependency injection, Spring configuration, component scanning, bean scopes and lifecycle, profiles, externalized properties, and deposit/withdrawal transaction history. See the implementation notes below for details.

### Phase 2: Spring Boot – User Profile — Planned / Not started

This will be an independent Spring Boot application for practising user-profile concepts. No application code or dependencies have been added.

### Phase 3: Spring Boot – Event Management — Planned / Not started

This will be an independent Spring Boot application for practising event-management concepts. No application code or dependencies have been added.

## Repository Structure

```text
spring-core-learning/
├── README.md
├── .gitignore
├── .github/
│   └── workflows/
│       └── maven.yml
├── spring-core/
│   └── wallet/
│       ├── pom.xml
│       └── src/
│           ├── main/
│           │   ├── java/
│           │   └── resources/
│           └── test/
│               └── java/
└── spring-boot/
    ├── user-profile/
    │   ├── pom.xml
    │   └── src/
    │       ├── main/
    │       │   ├── java/
    │       │   └── resources/
    │       └── test/
    │           └── java/
    └── event-management/
        ├── pom.xml
        └── src/
            ├── main/
            │   ├── java/
            │   └── resources/
            └── test/
                └── java/
```

Each directory containing a `pom.xml` is built independently. Only the Wallet currently has application code and dependencies.

## Wallet Implementation Notes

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

### 10. Externalized Configuration and Property Injection

This section demonstrates how application settings can be stored outside Java classes and injected into Spring-managed beans.

#### Externalized Configuration

Implemented using `src/main/resources/application.properties`.

```properties
wallet.minimum.balance = 50.0
wallet.maximum.deposit = 1000.0
```

The properties define two configurable wallet business limits:

- Minimum initial wallet balance: `50.0`
- Maximum deposit amount: `1000.0`

#### Property Configuration

Implemented using `WalletLimitConfig.java`.

- `@Component` registers `WalletLimitConfig` as a Spring-managed bean.
- `@Value("${wallet.minimum.balance}")` injects the configured minimum balance.
- `@Value("${wallet.maximum.deposit}")` injects the configured maximum deposit.
- `@PropertySource("classpath:application.properties")` loads the properties file into the Spring environment.

Both `JavaAppConfig` and `AnnotationAppConfig` load the property source so their application contexts can resolve the configured values.

#### Dependency Injection

`WalletServiceImpl` receives two dependencies through constructor injection:

- `WalletDao`: Handles wallet storage and retrieval.
- `WalletLimitConfig`: Provides configurable business limits.

The Java-based configuration supplies both dependencies when registering the `WalletService` bean.

#### Business Validation

The configured values are used by `WalletServiceImpl` to validate wallet operations.

- **Minimum balance validation:** A wallet cannot be created with an initial balance below `50.0`.
- **Maximum deposit validation:** A deposit cannot exceed `1000.0`.
- A deposit equal to the maximum limit is accepted.
- Existing validation against zero or negative deposits is preserved in the `Wallet` model.

`BigDecimal.compareTo()` is used to compare monetary values without relying on `BigDecimal.equals()` scale-sensitive equality.

#### Tests

`JavaAppConfigTest` verifies that the properties are injected correctly.

`WalletServiceTest` verifies:

- Wallet creation and retrieval.
- Deposit operations.
- Exception handling when a wallet does not exist.
- Rejection of an initial balance below the configured minimum.
- Acceptance of an initial balance equal to the configured minimum.
- Acceptance of a deposit equal to the configured maximum.
- Rejection of a deposit above the configured maximum.
- Preservation of the wallet balance when an excessive deposit is rejected.

#### Key Concepts Learned

- Externalized application configuration.
- `application.properties`.
- `@PropertySource`.
- `@Value`.
- `@Component`.
- Constructor dependency injection.
- Spring-managed configuration beans.
- Business validation using configurable properties.
- Testing Spring application contexts.

#### Verification

- Maven command: `mvn clean verify`
- Tests run: 16
- Failures: 0
- Errors: 0
- Skipped: 0
- Build result: SUCCESS

### 11. Wallet Transactions – Deposits, Withdrawals and Transaction History

This section demonstrates how wallet deposits and withdrawals can be recorded as transaction history in memory.

#### Transaction Model

Implemented using `Transaction.java` and `TransactionType.java`.

- `TransactionType` is a Java enum that supports `DEPOSIT` and `WITHDRAW`.
- A transaction records a wallet ID, transaction type, amount, date/time and transaction ID.
- `BigDecimal` represents monetary values.
- `LocalDateTime` stores the transaction timestamp.
- The transaction ID is generated as a UUID by the transaction DAO.
- Transaction construction validates that the wallet ID is not null or non-positive, the transaction type is not null and the amount is positive.
- The transaction ID can only be assigned once.

#### Transaction DAO Layer

Implemented using `TransactionDao.java` and `TransactionDaoImpl.java`.

- `TransactionDaoImpl` stores transactions in a private `HashMap`.
- The DAO provides `save()`, `findById()` and `findByWalletId()` operations.
- `save()` assigns a UUID to the transaction and stores it in memory.
- `findById()` uses `Optional` to represent whether a matching transaction exists.
- `findByWalletId()` uses the Java Stream API to filter transactions for a wallet.
- Transaction storage is in-memory and is not persisted to a database.

#### Wallet Operations

`WalletServiceImpl` provides deposit and withdrawal operations:

- Deposits and withdrawals must use positive amounts.
- The wallet model validates positive withdrawal amounts and ensures that the available balance is sufficient.
- The wallet service validates that a deposit does not exceed the maximum deposit configured by `WalletLimitConfig`.
- A successful deposit creates and records a `DEPOSIT` transaction.
- A successful withdrawal creates and records a `WITHDRAW` transaction.
- Failed withdrawals do not record a transaction.

#### Spring Dependency Injection

`WalletServiceImpl` receives `WalletDao`, `WalletLimitConfig` and `TransactionDao` through constructor injection.

- `JavaAppConfig` explicitly registers `TransactionDaoImpl` as a transaction DAO bean using `@Bean`.
- `AnnotationAppConfig` enables component scanning and discovers `TransactionDaoImpl` through `@Repository`.
- The appropriate transaction DAO implementation is injected into `WalletServiceImpl`.

#### Tests

`TransactionTest` verifies:

- Valid transaction creation.
- Date/time initialization.
- Rejection of null and non-positive wallet IDs.
- Rejection of a null transaction type.
- Rejection of a null transaction amount.
- Rejection of zero and negative transaction amounts.
- Transaction ID assignment.
- Rejection of empty or blank transaction IDs.
- Prevention of transaction ID reassignment.

`WalletTest` verifies:

- Valid deposits increase the wallet balance.
- Valid withdrawals decrease the wallet balance.
- `NaN`, positive infinity, negative infinity, zero and negative amounts are rejected by deposits and withdrawals.
- Rejected operations leave the wallet balance unchanged.

`WalletServiceTest` verifies:

- Deposit operations.
- Withdrawal operations.
- Rejection of withdrawals above the available balance.
- Rejection of zero or negative withdrawals.
- Recording a `DEPOSIT` transaction after a successful deposit.
- Recording a `WITHDRAW` transaction after a successful withdrawal.

#### Verification

- Maven command: `mvn clean verify`
- Tests run: 33
- Failures: 0
- Errors: 0
- Skipped: 0
- Build result: SUCCESS

## Wallet Source Layout

```text
spring-core/wallet/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/se/lexicon/wallet/
    │   │   ├── config/       (Spring configuration)
    │   │   ├── dao/          (Wallet and transaction DAOs)
    │   │   ├── lifecycle/
    │   │   ├── model/
    │   │   ├── notification/
    │   │   ├── scope/
    │   │   ├── service/
    │   │   └── Main.java
    │   └── resources/application.properties
    └── test/java/se/lexicon/wallet/
        ├── config/
        ├── lifecycle/
        ├── model/
        ├── notification/
        ├── scope/
        └── service/
```

## Running the Application

From the Wallet project directory (`spring-core/wallet/`), run the application from IntelliJ IDEA by executing `Main.java`.

The application creates a Spring application context, retrieves the `WalletService` bean, and can create wallets and perform deposit and withdrawal operations. Successful deposits and withdrawals are recorded as transactions in memory.

Expected output:

```text
Wallet Balance: 150.0
```

## Building and Testing the Wallet

Run the following command from `spring-core/wallet/`:

```bash
mvn clean verify
```

The tests cover:

- Wallet creation and retrieval.
- Wallet deposit operations.
- Wallet withdrawal operations.
- Wallet finite positive amount validation.
- Transaction creation and validation.
- Transaction ID assignment.
- Deposit transaction recording.
- Withdrawal transaction recording.
- Exception handling when a wallet does not exist.
- Minimum wallet balance validation.
- Maximum deposit validation.
- Spring bean registration.
- Singleton bean behaviour.
- Bean lifecycle.
- Spring configuration and property injection.

## Spring Concepts Practised

- Inversion of Control (IoC)
- Dependency Injection (DI)
- Spring Beans
- ApplicationContext
- Java-based Spring Configuration
- `@Configuration`
- `@Bean`
- `@Component`
- `@ComponentScan`
- `@Repository`
- `@Service`
- `@Value`
- `@PropertySource`
- Constructor Injection
- Singleton Bean Scope
- Prototype Bean Scope
- Bean Lifecycle
- Spring Profiles
- Externalized Configuration
- Property Injection
- Business Validation
- Java Enums
- `BigDecimal`
- `LocalDateTime`
- UUID Generation
- DAO Abstraction
- In-Memory Transaction Storage
- Java Stream API
- Transaction Modelling

## Build and Continuous Integration

The repository uses GitHub Actions to automate Maven verification of the Wallet project.

The workflow runs `mvn clean verify` from `spring-core/wallet/`:

This checks that the Wallet compiles and its automated tests pass when changes are pushed or submitted through a pull request.

## Learning Objectives

The repository develops practical Spring knowledge through independent projects, beginning with Spring Framework fundamentals and progressing to Spring Boot applications.

## Future Learning Roadmap

1. Complete and maintain the Spring Core Wallet learning project.
2. Start the independent Spring Boot User Profile application.
3. Start the independent Spring Boot Event Management application.
4. Select and document technologies, dependencies, and learning outcomes as each planned phase begins.