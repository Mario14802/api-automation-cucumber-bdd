# API Automation Framework Architecture

This document outlines the architectural design and package structure of the API Automation Framework, built with Java, RestAssured, Cucumber (BDD), and Maven.

## 🏗️ Architectural Overview

The framework follows a **layered architecture** that promotes separation of concerns, reusability, and maintainability. It implements the Page Object Model (POM) pattern adapted for API testing, combined with BDD principles.

### Core Principles

- **Layered Design**: Each layer has a specific responsibility
- **Dependency Injection**: PicoContainer manages object lifecycles
- **Type Safety**: Strong typing with POJOs for requests/responses
- **Configuration Management**: Externalized properties with Owner library
- **BDD Integration**: Cucumber for executable specifications

## 📁 Package Structure

```
src/
├── main/java/org/example/
│   └── App.java                           # Main application class (minimal)
│
└── test/
    ├── java/
    │   ├── assertions/
    │   │   └── ResponseAssertions.java     # Response validation utilities
    │   ├── configbuilder/
    │   │   ├── PropertyConfig.java         # Configuration interface (Owner)
    │   │   └── PropertyUtil.java           # Configuration utilities
    │   ├── context/
    │   │   └── ScenarioContext.java        # Data sharing between steps
    │   ├── hooks/
    │   │   └── Hooks.java                  # Cucumber hooks (setup/teardown)
    │   ├── models/
    │   │   ├── auth/
    │   │   │   ├── login/
    │   │   │   │   ├── LoginRequest.java       # Login request POJO
    │   │   │   │   └── LoginResponse.java      # Login response POJO
    │   │   │   └── register/
    │   │   │       ├── RegisterRequest.java    # Register request POJO
    │   │   │       └── RegisterResponse.java   # Register response POJO
    │   │   └── payment/
    │   │       ├── PaymentRequest.java     # Payment request POJO
    │   │       └── PaymentResponse.java    # Payment response POJO
    │   ├── runners/
    │   │   └── TestRunner.java             # JUnit 5 test suite runner
    │   ├── services/
    │   │   ├── BaseServices.java           # Base service with generic request method
    │   │   ├── auth/
    │   │   │   └── AuthServices.java       # Authentication API services
    │   │   └── payment/
    │   │       └── PaymentServices.java    # Payment API services
    │   ├── stepdefinitions/
    │   │   └── auth/
    │   │       ├── LoginSteps.java         # Login step definitions
    │   │       └── RegisterSteps.java      # Register step definitions
    │   └── utils/
    │       ├── ConfigManager.java          # Configuration manager singleton
    │       └── RequestBuilder.java         # HTTP request builder
    │
    └── resources/
        ├── config.properties               # Application configuration
        └── features/
            └── auth/
                ├── login.feature           # Login feature scenarios
                └── register.feature        # Register feature scenarios
```

## 🔄 Architecture Flow

```text
┌─────────────────────────────┐
│        Test Execution       │
│   (JUnit 5 + Cucumber)      │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│      Feature Files          │
│   (.feature - Gherkin)      │
│ - Business scenarios        │
│ - Given/When/Then steps     │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│    Step Definitions         │
│   (Maps Gherkin to Java)    │
│ - Translates steps          │
│ - Uses DI for dependencies  │
│ - Interacts with Context    │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│    Scenario Context         │
│   (Data Sharing Layer)      │
│ - Map<String, Object>       │
│ - Stores requests/responses │
│ - Shares tokens, IDs        │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│     Service Layer           │
│   (API Interaction)         │
│ - Extends BaseServices      │
│ - Domain-specific methods   │
│ - Calls sendRequest()       │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│    Base Services            │
│   (Generic Request Logic)   │
│ - sendRequest(Method, path, │
│   body)                     │
│ - prepareRequest()          │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│     Utils Layer             │
│   (Infrastructure)          │
│ - RequestBuilder: HTTP spec │
│ - ConfigManager: Properties │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│       API Server            │
│   (External System)         │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│   Response Assertions       │
│   (Validation Layer)        │
│ - Status code checks        │
│ - Body extractions          │
│ - Custom validations        │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│     Test Reports            │
│   (HTML/Pretty Output)      │
└─────────────────────────────┘
```

## 📦 Layer Descriptions

### 1. Test Execution Layer (`runners/`)
- **Purpose**: Entry point for test execution
- **Technology**: JUnit 5 Platform Suite
- **Responsibilities**:
  - Configures Cucumber engine
  - Specifies feature file locations
  - Defines glue packages (step definitions)
  - Sets up reporting plugins

### 2. Feature Layer (`resources/features/`)
- **Purpose**: Business-readable test specifications
- **Technology**: Gherkin (Cucumber)
- **Responsibilities**:
  - Defines scenarios in natural language
  - Uses Given/When/Then structure
  - Supports data-driven testing with Examples

### 3. Step Definitions Layer (`stepdefinitions/`)
- **Purpose**: Bridge between Gherkin and Java code
- **Technology**: Cucumber Java
- **Responsibilities**:
  - Maps Gherkin steps to Java methods
  - Uses Dependency Injection (PicoContainer)
  - Interacts with ScenarioContext for data sharing
  - Calls service layer methods

### 4. Context Layer (`context/`)
- **Purpose**: Data sharing between Cucumber steps
- **Technology**: Java Collections (HashMap)
- **Responsibilities**:
  - Stores scenario-specific data
  - Shares objects between steps
  - Manages tokens, IDs, responses

### 5. Service Layer (`services/`)
- **Purpose**: API interaction logic
- **Technology**: RestAssured + Custom base class
- **Responsibilities**:
  - Domain-specific API methods
  - Extends BaseServices for common functionality
  - Handles request/response objects

### 6. Base Services Layer (`services/BaseServices.java`)
- **Purpose**: Generic HTTP request handling
- **Technology**: RestAssured
- **Responsibilities**:
  - Generic `sendRequest()` method
  - Request preparation logic
  - HTTP method handling (GET, POST, PUT, etc.)

### 7. Utils Layer (`utils/`)
- **Purpose**: Infrastructure utilities
- **Technology**: RestAssured + Owner library
- **Responsibilities**:
  - `RequestBuilder`: Creates HTTP request specifications
  - `ConfigManager`: Loads configuration properties

### 8. Configuration Layer (`configbuilder/`)
- **Purpose**: External configuration management
- **Technology**: Owner library
- **Responsibilities**:
  - Defines configuration interfaces
  - Maps properties to Java methods
  - Supports type-safe configuration access

### 9. Models Layer (`models/`)
- **Purpose**: Data transfer objects
- **Technology**: Lombok + Jackson
- **Responsibilities**:
  - Request/Response POJOs
  - JSON serialization/deserialization
  - Type-safe data handling

### 10. Assertions Layer (`assertions/`)
- **Purpose**: Response validation
- **Technology**: JUnit 5 Assertions
- **Responsibilities**:
  - Status code validation
  - Response body extraction
  - Custom assertion methods

### 11. Hooks Layer (`hooks/`)
- **Purpose**: Test lifecycle management
- **Technology**: Cucumber Hooks
- **Responsibilities**:
  - Setup before scenarios
  - Cleanup after scenarios
  - Context management

## 🔗 Dependencies & Relationships

### Key Dependencies

- **Cucumber PicoContainer**: Enables Dependency Injection
- **RestAssured**: HTTP client for API testing
- **Jackson**: JSON processing
- **Lombok**: Reduces boilerplate code
- **Owner**: Configuration management
- **JUnit 5**: Test execution platform

### Layer Dependencies

```
Step Definitions → Services, Context, Assertions
Services → BaseServices, Models
BaseServices → Utils (RequestBuilder)
Utils → Config (ConfigManager)
ConfigManager → ConfigBuilder (PropertyConfig)
Assertions → Models
Hooks → Context
```

## 🎯 Design Patterns Used

- **Layered Architecture**: Separation of concerns
- **Dependency Injection**: Loose coupling via PicoContainer
- **Template Method**: BaseServices provides generic request logic
- **Singleton**: ConfigManager for configuration access
- **Factory**: RequestBuilder for HTTP specifications
- **Data Transfer Object**: Models for request/response data

## 📊 Benefits of This Architecture

- **Maintainability**: Changes in one layer don't affect others
- **Reusability**: Generic components can be reused across features
- **Scalability**: Easy to add new APIs and test scenarios
- **Testability**: Each layer can be unit tested independently
- **Readability**: Clear separation makes code easier to understand
- **Type Safety**: Strong typing prevents runtime errors

This architecture provides a solid foundation for API automation testing, balancing flexibility with structure and promoting best practices in test automation.</content>
<parameter name="filePath">C:\Users\MARIO\OneDrive\Desktop\API_Framework\API-Automation\ARCH.md
