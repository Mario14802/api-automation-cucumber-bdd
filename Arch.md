# API Automation Framework Documentation

This document describes a **scalable Cucumber + API automation framework** using Java, organized to handle multiple APIs efficiently.

---

## Project Structure

```text
test
 ├── java
 │    ├── runners
 │    │    └── TestRunner.java                  # Executes all feature files
 │    │
 │    ├── stepdefinitions
 │    │    ├── auth
 │    │    │    ├── LoginSteps.java
 │    │    │    └── RegisterSteps.java
 │    │    ├── user
 │    │    │    ├── GetUserSteps.java
 │    │    │    └── UpdateUserSteps.java
 │    │    └── product
 │    │         ├── GetProductSteps.java
 │    │         └── CreateProductSteps.java
 │    │
 │    ├── hooks
 │    │    └── hooks.java                       # Setup & teardown for scenarios
 │    │
 │    ├── services
 │    │    ├── auth
 │    │    │    └── AuthService.java
 │    │    ├── user
 │    │    │    └── UserService.java
 │    │    └── product
 │    │         └── ProductService.java
 │    │
 │    ├── utils
 │    │    ├── RequestBuilder.java
 │    │    └── ConfigReader.java
 │    │
 │    ├── models
 │    │    ├── auth
 │    │    │    ├── request
 │    │    │    │    └── LoginRequest.java
 │    │    │    └── response
 │    │    │         └── LoginResponse.java
 │    │    ├── user
 │    │    │    ├── request
 │    │    │    └── response
 │    │    └── product
 │    │         ├── request
 │    │         └── response
 │    │
 │    ├── constants
 │    │    └── ApiConstants.java               # Base URLs, headers, static values
 │    │
 │    ├── context
 │    │    └── ScenarioContext.java            # Stores scenario-specific data
 │    │
 │    └── assertions
 │         └── ResponseAssertions.java         # Validates API responses
 │
 └── resources
      ├── features
      │    ├── auth
      │    │    ├── login.feature
      │    │    └── register.feature
      │    ├── user
      │    │    ├── getUser.feature
      │    │    └── updateUser.feature
      │    └── product
      │         ├── createProduct.feature
      │         └── getProduct.feature
      │
      ├── config
      │    └── config.properties                # Base URL, environment, credentials
      │
      └── testdata
           ├── auth
           │    └── loginData.json
           ├── user
           │    └── userData.json
           └── product
                └── productData.json