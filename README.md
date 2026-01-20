# Bank Account Management System

## Overview
A Java-based banking system demonstrating clean object-oriented design,
transaction processing, validation, exception handling, and testability.

## Key Design Decisions
- Clean package separation (entity, enum, exception, service)
- Service-driven architecture via `BankService`
- Immutable transaction records with correlation IDs
- Transfer recorded in both source and destination accounts
- Explicit exception handling for invalid operations

## Account Rules
### Checking
- No minimum balance
- First 10 transactions free
- $2.50 per transaction thereafter

### Savings
- Minimum balance $100
- Maximum 5 withdrawals per month
- 2% monthly interest

## Monthly Processing
- Monthly statements generated using `YearMonth`
- Interest applied via batch-style month-end job
- Monthly transaction counters reset automatically

## Build & Test
```bash
mvn clean test
