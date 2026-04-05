# API Automation Framework Flow

This diagram explains the **execution flow** in the framework from feature files to assertions.

```text
┌────────────────────────┐
│ Feature File (.feature)│
│ Example: login.feature │
└─────────────┬──────────┘
              │
              ▼
┌────────────────────────┐
│   Step Definitions     │
│   Example: LoginSteps  │
│ - Maps Gherkin steps   │
│ - Calls Service layer  │
└─────────────┬──────────┘
              │
              ▼
┌────────────────────────┐
│   Scenario Context     │
│ - Stores tokens, IDs   │
│ - Shares data between  │
│   steps                │
└─────────────┬──────────┘
              │
              ▼
┌────────────────────────┐
│   Service Layer        │
│   Example: AuthService │
│ - Sends API requests   │
│ - Handles responses    │
└─────────────┬──────────┘
              │
              ▼
┌────────────────────────┐
│   Utils & Config       │
│ - RequestBuilder       │
│ - ConfigReader         │
│ - JSON serialization   │
└─────────────┬──────────┘
              │
              ▼
┌────────────────────────┐
│       API Server       │
│ - Processes requests   │
│ - Returns responses    │
└─────────────┬──────────┘
              │
              ▼
┌────────────────────────┐
│    Response Assertions │
│ - Validate status code │
│ - Validate response    │
│   body, tokens, etc.   │
└─────────────┬──────────┘
              │
              ▼
┌────────────────────────┐
│      Test Report       │
│ - Pretty / HTML        │
│ - Shows scenario pass/ │
│   fail                 │
└────────────────────────┘