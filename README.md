# Java MySQL Transaction Program – Bank Account Transfer

## 📌 Overview
This Java program demonstrates how to perform **money transfer transactions** between two accounts using **JDBC** and **MySQL**.  
It ensures **transaction safety** by using:
- **Auto-commit off** (manual transaction control)
- **Commit** if both debit and credit succeed
- **Rollback** if there is insufficient balance or an error

---

## ⚙️ Features
- Transfer funds between two accounts
- Check balances before and after transaction
- Rollback on failure (ensures data consistency)
- Uses **PreparedStatement** to prevent SQL injection

---

## 🛠️ Technologies Used
- **Java** (JDK 8+)
- **MySQL Database**
- **JDBC** (Java Database Connectivity)

---

## 📂 Database Setup
Run the following SQL in MySQL before running the program:

```sql
CREATE DATABASE lenden;

USE lenden;

CREATE TABLE accounts (
    account_number INT PRIMARY KEY,
    balance DOUBLE NOT NULL
);

-- Sample data
INSERT INTO accounts (account_number, balance) VALUES
(101, 5000.00),
(102, 2000.00);
```
----

##📜 How It Works

The user enters:

Sender account number

Receiver account number

Transfer amount

Program checks if the sender has sufficient balance

If sufficient:

Debit from sender

Credit to receiver

Commit the transaction

If insufficient:

Rollback the transaction

 ----
  
▶️ Running the Program
1️⃣ Compile
javac Main.java

2️⃣ Run
java Main

---

###💻  Output
✅ Successful Transfer
Enter sender account number: 101
Enter receiver account number: 102
Enter amount to transfer: 1000

--- Balances Before Transaction ---
Account 101 → Balance: 5000.0
Account 102 → Balance: 2000.0

Transaction successful!

--- Balances After Transaction ---
Account 101 → Balance: 4000.0
Account 102 → Balance: 3000.0

----

###❌ Failed Transfer (Insufficient Balance)
Enter sender account number: 101
Enter receiver account number: 102
Enter amount to transfer: 6000

--- Balances Before Transaction ---
Account 101 → Balance: 5000.0
Account 102 → Balance: 2000.0

Transaction failed: Insufficient balance.

----

###👩‍💻 Author

Aditi Belwal
📍 BTech CSE (AI & ML)
🌐 GitHub: aditibelwal007 
