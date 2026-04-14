
## 🔄 Flow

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
