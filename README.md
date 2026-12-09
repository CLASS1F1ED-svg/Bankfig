# Activity 3: Banking Application

A Java console program that demonstrates object-oriented programming through a simple bank account model.

## Features

- Encapsulated account number, account holder, account type, and balance.
- Default and parameterized constructors.
- Getters and setters for account details; balance changes only through transactions.
- Savings and Current account types, non-empty details, and unique account numbers.
- Validated deposits and withdrawals, including insufficient-funds handling.
- A demo that shows valid operations and catches invalid inputs.

## Run

Requires Java 17 or later. From the repository root, compile the banking package and run the demo:

```sh
javac -d out src/banking/*.java
java -cp out banking.Main
```
