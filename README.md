# API Automation Framework

A robust and scalable API automation framework built with Java, RestAssured, Cucumber (BDD), and Maven. This framework enables efficient testing of REST APIs through a clean, layered architecture that promotes reusability, maintainability, and ease of extension.

## 📋 Table of Contents

- [Project Context](#-project-context)
- [Architecture Overview](#-architecture-overview)
- [Project Structure](#-project-structure)
- [Framework Design](#-framework-design)
- [API Handling Design](#-api-handling-design)
- [ScenarioContext](#-scenariocontext)
- [Dependency Injection](#-dependency-injection)
- [Example Flow](#-example-flow)
- [Key Features](#-key-features)
- [Getting Started](#-getting-started)
- [Running Tests](#-running-tests)

---

## 📌 Project Context

This project is an API Automation Framework designed for testing RESTful APIs using Behavior-Driven Development (BDD) principles. It leverages:

- **Java** — Core programming language
- **RestAssured** — For API testing and validation
- **Cucumber** — BDD framework for writing executable specifications
- **Maven** — Build automation and dependency management

---

## 🏗️ Architecture Overview

The framework follows a layered architecture that separates concerns and promotes clean code principles. Each layer has a specific responsibility, making the framework highly modular and extensible.

### Project Structure

The codebase is organized into logical layers with clear responsibilities:

| Layer | Description                                                                                                                         |
|---|-------------------------------------------------------------------------------------------------------------------------------------|
| `stepdefinitions/` | Cucumber step definitions that translate Gherkin scenarios into executable code                                                     |
| `services/` | API service classes (e.g., `AuthServices`, `PaymentServices`) encapsulating business logic                                          |
| `context/` | `ScenarioContext` for sharing data between Cucumber steps within a scenario                                                         |
| `utils/` | Utility classes like `RequestBuilder` for constructing HTTP requests and `testdata` to provide test the data to bes used in testing |
| `assertions/` | Response validation logic and custom assertion methods                                                                              |
| `models/` | Request and response POJOs for type-safe data handling                                                                              |
| `configbuilder/` | Configuration properties and environment-specific settings                                                                          |
| `hooks/` | Cucumber hooks for setup/teardown operations                                                                                        |
| `runners/` | Test runners for executing Cucumber scenarios                                                                                       |

### Framework Design

The framework implements a clear flow from test specification to API execution:

```
Feature File (Gherkin)
        ↓
Step Definitions
        ↓
Services (e.g., AuthServices)
        ↓
BaseService (sendRequest)
        ↓
RequestBuilder
        ↓
API
```

This layered approach ensures:

- **Separation of Concerns** — Each layer handles a specific aspect of the testing process
- **Reusability** — Common functionality is abstracted into reusable components
- **Maintainability** — Changes in one layer don't affect others
- **Testability** — Individual components can be unit tested independently

---

## 🔧 API Handling Design

The framework employs a generic approach to API request handling that minimizes boilerplate code and maximizes scalability.

### Generic Request Method

At the core is a generic `sendRequest(Method, path, body)` method in `BaseService` that handles all HTTP operations. This method:

- Accepts HTTP method, endpoint path, and request body as parameters
- Configures headers, authentication, and other common request properties
- Executes the request using RestAssured
- Returns a standardized response object

### Separation of Concerns

Request handling is divided into two distinct phases:

1. **Request Preparation** — Building the request object with all necessary data
2. **Request Execution** — Sending the prepared request via the service layer

This separation:

- **Reduces Boilerplate** — Eliminates repetitive request construction code
- **Improves Scalability** — New API endpoints can be added with minimal code changes
- **Enhances Maintainability** — Request logic is centralized and easily modifiable

---

## 📊 ScenarioContext

`ScenarioContext` serves as a data-sharing mechanism between Cucumber steps within the same scenario.

### Purpose

Since Cucumber steps are stateless by design, `ScenarioContext` provides a way to:

- Store and retrieve data across multiple steps
- Maintain scenario-specific state
- Share complex objects between steps

### Implementation

The context uses a `Map<String, Object>` to store key-value pairs:

```java
private Map<String, Object> scenarioContext = new HashMap<>();
```

### Example Use Cases

- **Storing Requests** — Save prepared request objects for later execution
- **Storing Responses** — Cache API responses for validation in subsequent steps
- **Storing Tokens** — Preserve authentication tokens for use in authenticated requests

```
// Store a request
context.set("loginRequest", request);

// Retrieve in another step
LoginRequest request = (LoginRequest) context.get("loginRequest");
```

---

## 🔗 Dependency Injection

Dependency Injection (DI) is a design pattern that promotes loose coupling and improves testability by externalizing object creation and dependency management.

### What is Dependency Injection?

DI is a technique where objects receive their dependencies from an external source rather than creating them internally. This "inversion of control" makes code more modular and easier to test.

### Implementation in This Framework

The framework uses **constructor injection** with PicoContainer, Cucumber's built-in DI container:

```
public class LoginSteps {
    private final AuthServices authService;
    private final ScenarioContext context;

    public LoginSteps(AuthServices authService, ScenarioContext context) {
        this.authService = authService;
        this.context = context;
    }
}
```

### Why Dependency Injection?

- **Avoids Manual Object Creation** — No need for `new` keywords scattered throughout the code
- **Ensures Same Instance Per Scenario** — PicoContainer manages object lifecycle, providing the same instance across steps
- **Improves Maintainability** — Dependencies are declared explicitly, making code easier to understand and modify
- **Enhances Scalability** — New dependencies can be added without changing existing code

### DI vs. Alternatives

| Approach | Description |
|---|---|
| **DI (PicoContainer)** | Eliminates `new` calls, reduces coupling, improves testability |
| **Manual Instantiation** | Requires `new` calls everywhere, tightly coupled, harder to test |
| **ThreadLocal** | Less control over object lifecycle; not ideal for scenario-based testing |

---

## 🔄 Example Flow

Here is a walkthrough of a typical login scenario to illustrate the framework in action.

**Step 1 — Prepare the request**

The Cucumber step creates a login request object and stores it in the context.

```
@Given("the user prepares login request with {string} and {string}")
public void theUserPreparesLoginRequestWith(String email, String password) {
    LoginRequest request = new LoginRequest(email, password);
    context.set("loginRequest", request);
}
```

**Step 2 — Execute the request**

The request is retrieved and sent via `AuthServices`. The response is stored for later use.

```
@When("the user sends a POST request to login")
public void sendLoginRequest() {
    LoginRequest request = (LoginRequest) context.get("loginRequest");
    Response response = authService.login(request);
    context.set("loginResponse", response);
}
```

**Step 3 — Process the response**

On a successful login, the authentication token is extracted and stored.

```
if (response.getStatusCode() == 200) {
    LoginResponse loginResponse = response.as(LoginResponse.class);
    context.set("token", loginResponse.getToken());
}
```

**Step 4 — Validate the response**

The expected status code is asserted against the actual response.

```
@Then("the response status should be {int}")
public void validateStatusCode(int expectedStatus) {
    Response response = (Response) context.get("loginResponse");
    assert response.getStatusCode() == expectedStatus;
}
```

---

## ✨ Key Features

- **Reusable Request Handling** — Generic methods reduce code duplication
- **Clean Architecture** — Layered design with clear separation of concerns
- **Scalable Design** — Easy to extend for new APIs and test scenarios
- **BDD Support** — Cucumber enables collaboration between technical and non-technical team members
- **Dependency Injection** — PicoContainer integration ensures proper object lifecycle management
- **Type-Safe Models** — POJOs for requests and responses improve reliability
- **Comprehensive Assertions** — Custom assertion methods for thorough validation
- **Configuration Management** — Environment-specific settings via properties files

---

## 🚀 Getting Started

### Prerequisites

- Java 11 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Installation

1. Clone the repository:

```bash
git clone <repository-url>
cd api-automation-framework
```

2. Install dependencies:

```bash
mvn clean install
```

---

## 🧪 Running Tests

Execute all Cucumber tests using Maven:

```bash
mvn test
```

Run a specific suite using tags:

```bash
mvn test -Dcucumber.filter.tags="@login"
```

Test reports are generated at:

```
target/cucumber-report.html
```

---

> This framework provides a solid foundation for API automation testing, combining best practices in software design with practical testing methodologies. The modular architecture ensures that it can grow with your testing needs while maintaining code quality and readability.
