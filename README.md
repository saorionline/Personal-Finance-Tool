# Personal Finance CLI Tool

## Project Architecture
- **UI Layer:** Command-line interface for user input.
- **Service Layer:** Logic for calculating monthly totals and filtering expenses.
- **Persistence Layer:** Java JDBC connecting to Oracle (or File handling fallback).

## Database Schema (Planned)
- `EXPENSES` (ID, Amount, Date, CategoryID, Description)
- `CATEGORIES` (ID, Name)

## Planned Git Workflow
1. `feat: initial project setup and domain models`
2. `feat: implement CLI menu system`
3. `feat: add Oracle JDBC connectivity`
4. `docs: update installation instructions`

## 1. The Data Flow Connection
In your Main.java, when the user selects Option 1 (Add Expense), you aren't just printing strings; you are "instantiating" (creating) an Expense object.