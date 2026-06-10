# Reward Service — Spring Boot REST API

## Project Overview
A RESTful API that calculates reward points earned by customers
based on their purchase transactions over a configurable time period.

## Reward Calculation Logic
- 2 points for every dollar spent **over $100** per transaction
- 1 point for every dollar spent **between $50 and $100** per transaction
- Example: $120 purchase = 2×$20 + 1×$50 = **90 points**

## Architecture
Controller → Service (Interface + Impl) → Repository → H2 Database

## Package Structure
com.retailer.rewards
├── controller       # REST endpoints
├── dto              # Response objects
├── entity           # JPA entities
├── exception        # Custom exceptions + global handler
├── repository       # Spring Data JPA interfaces
├── service          # Business logic interface + implementation
└── util             # RewardCalculator utility

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/rewards/{customerId}` | Rewards for a specific customer |
| GET | `/api/rewards/allCustomers` | Rewards for all customers |

## Build & Run
```bash
# Build
mvn clean install

# Run
mvn spring-boot:run

# Access API
http://localhost:8080/api/rewards/allCustomers
http://localhost:8080/api/rewards/101
```

## Testing
```bash
mvn test
```
Tests include:
- Unit tests for calculation logic (`RewardCalculatorTest`)
- Unit tests for service layer with mocked repos (`RewardServiceImplTest`)
- Integration tests for controller layer (`RewardControllerIntegrationTest`)

## Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- H2 In-Memory Database
- JUnit 5 + Mockito
- Maven