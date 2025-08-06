# Casekaro Website Automation

This is an automation testing project for the Casekaro website using Playwright with Java, JUnit, and Cucumber.

The main goal of this project is to test the functionality of searching mobile covers, selecting a brand (like Apple), applying filters like "In Stock", and checking if the correct product appears with the correct URL.

---

## Technologies Used

- Playwright (Java)
- JUnit
- Cucumber (BDD)
- Maven

---

## What This Project Does

- Opens the Casekaro homepage
- Navigates to the Mobile Covers section
- Searches for "iPhone 16 Pro"
- Selects the Apple brand
- Applies the "In Stock" filter
- Verifies that only Apple products are shown
- Checks if the URL contains the selected product name

---

## How to Run

1. Clone the project  
2. Make sure Java and Maven are installed  
3. Run the tests using this command:
```bash
mvn clean test


Author
Akash Kumar Mishra
