# Banking Application

A console-based **Banking Management System** developed using **Java and Hibernate**. The application allows users to create bank accounts, deposit and withdraw money, view account details, and check account balances.

## Features

* Create a new bank account
* Validate account holder age (18+)
* Deposit money into an account
* Withdraw money from an account
* Check account balance
* View complete account details
* Search accounts using account number
* Store and manage account data using Hibernate ORM
* Persist data in a relational database

## Technologies Used

* **Java**
* **Hibernate ORM**
* **JPA**
* **MySQL**
* **Maven**
* **Eclipse / IntelliJ IDEA**
* **Git & GitHub**

## Project Structure

```text
src
└── main
    └── java
        ├── com.model
        │   └── Account.java
        │
        ├── com.service
        │   └── Bank.java
        │
        ├── com.client
        │   └── Test.java
        │
        └── com.config
            └── HibernateUtil.java
```

### Main Classes

**Account.java**

* Represents the bank account entity.
* Mapped to the database using JPA/Hibernate annotations.
* Contains account number, holder name, contact, age, and balance.

**Bank.java**

* Contains the main banking operations.
* Handles account creation, deposits, withdrawals, account details, and balance checking.
* Uses Hibernate `Session`, `SessionFactory`, and `Transaction` for database operations.

**Test.java**

* Contains the `main()` method.
* Provides a menu-driven console interface for interacting with the banking system.

**HibernateUtil.java**

* Configures and provides the Hibernate `SessionFactory`.

## Application Menu

```text
Welcome To The Bank

1. Create Account
2. Deposit Money
3. Withdraw Money
4. View Details
5. Check Balance
6. Exit
```

## How It Works

### 1. Create Account

The user enters:

* Account number
* Account holder name
* Contact number
* Age
* Initial balance

The application validates that the account holder is at least 18 years old before saving the account to the database.

### 2. Deposit Money

The user enters an account number and deposit amount. If the account exists and the amount is valid, the amount is added to the existing balance.

### 3. Withdraw Money

The user enters an account number and withdrawal amount. The application checks whether sufficient balance is available before processing the withdrawal.

### 4. View Account Details

The application retrieves the account using its account number and displays the account holder's details and current balance.

### 5. Check Balance

The current balance of a particular account can be viewed using the account number.

## Hibernate Concepts Used

This project demonstrates basic Hibernate ORM concepts such as:

* `@Entity`
* `@Id`
* `SessionFactory`
* `Session`
* `Transaction`
* `session.persist()`
* `session.get()`
* Entity state management
* Database persistence using Hibernate

## Database

The application uses **MySQL** as the database.

The `Account` entity is mapped to a database table through Hibernate.

Example fields:

| Field      | Data Type |
| ---------- | --------- |
| accNo      | int       |
| personName | String    |
| contact    | long      |
| age        | int       |
| balance    | double    |

## Setup & Installation

1. Clone the repository.

```bash
git clone <your-github-repository-url>
```

2. Open the project in Eclipse or IntelliJ IDEA.

3. Configure the MySQL database.

4. Update the Hibernate/database configuration with your MySQL username, password, and database name.

5. Make sure the required Hibernate and MySQL dependencies are available in the project.

6. Run `Test.java`.

## Example

```text
Welcome To The Bank

Enter a choice:

1. Create Account
2. Deposit Money
3. Withdraw Money
4. View Details
5. Check Balance
6. Exit
```

The user can select an operation from the menu and interact with the banking system through the console.

## Future Improvements

* Add account deletion functionality
* Add account update functionality
* Add transaction history
* Add PIN/password authentication
* Add fund transfer between accounts
* Add exception handling and input validation
* Add a graphical or web-based user interface
* Improve database security and validation

## Author

**Dhanashree Patil**

Computer Engineering Student
Java | Spring Boot | Hibernate | MySQL
