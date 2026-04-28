# 🏦 Bank Account Management System (Java)

## 📌 Overview

A simple banking system built using Java and OOP concepts.
Supports basic operations like account creation, deposit, withdrawal, balance check, and mini statement.

---

## 👥 Actors

* Customer (Account Holder)

---

## ⚙️ Preconditions

* User must have a valid account
* Account should be active
* User must authenticate using PIN

---

## 🚀 Features Implemented

* Create Account
* Deposit Money
* Withdraw Money
* Check Balance
* View Mini Statement
* Close Account

---

## 🔄 Main Flow

1. User enters account number and PIN
2. System authenticates user
3. User selects operation
4. System processes request
5. Transaction is stored
6. Updated balance is shown

---

## ❌ Exception Handling

* Invalid PIN → Authentication failed
* Insufficient Balance → Withdrawal denied
* Account not found → Error message shown

---

## 🧩 Class Design (Implemented)

### 🔹 Account

**Attributes:**

* accountNumber
* holderName
* balance
* accountType
* status
* pin

**Methods:**

* deposit()
* withdraw()
* getBalance()

---

### 🔹 Transaction

**Attributes:**

* txnId
* fromAccount
* toAccount
* amount
* type
* timestamp
* status

---

### 🔹 Customer

**Attributes:**

* customerId
* name
* phone
* accounts

---

### 🔹 MiniStatement

**Attributes:**

* accountNumber
* transactions

**Methods:**

* addTransaction()
* show()

---

## 🛠️ Tech Used

* Java
* OOP Concepts
* ArrayList (Collections)

---

## 💡 Key Concepts Used

* Encapsulation
* Classes & Objects
* Method abstraction
* Basic data handling using collections

---

## 🚀 How to Run

```bash
javac Main.java
java Main
```

---

## 📌 Note

This project focuses on core banking operations and OOP implementation.
Advanced features like fund transfer, interest calculation, and external banking systems are not included.
