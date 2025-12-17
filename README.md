# 🏦 Bank of Bharat (BOB)

A **core banking backend application** built using **Java & Spring Boot**, designed to act as a **central banking and payment service** for multiple client applications such as **UPI apps, flight booking systems, wallets, and fintech platforms**.

---

## 🚀 Key Features
- 👤 User authentication with **JWT security**
- 🏦 Bank account management
- 💰 Balance inquiry
- 🔁 Fund transfer between accounts
- 📜 Transaction recording
- 🔐 Secured REST APIs
- 🔗 Easily integrable with external applications

---

## 🛠 Tech Stack
- ☕ Java 17  
- 🌱 Spring Boot  
- 🔐 Spring Security + JWT  
- 🗄 Spring Data JPA  
- 🐬 MySQL  
- 📦 Maven  

---

## 📁 Project Structure
```
bank-of-bharat-bob
│── src/main/java/com/bob
│   ├── BankOfBharatApplication.java
│   ├── controller
│   │   ├── AuthController.java
│   │   ├── AccountController.java
│   │   └── TransactionController.java
│   ├── service
│   │   ├── AuthService.java
│   │   ├── AccountService.java
│   │   └── TransactionService.java
│   ├── repository
│   │   ├── UserRepository.java
│   │   ├── AccountRepository.java
│   │   └── TransactionRepository.java
│   ├── model
│   │   ├── User.java
│   │   ├── Account.java
│   │   └── Transaction.java
│   └── security
│       ├── JwtUtil.java
│       └── SecurityConfig.java
│
│── src/main/resources
│   └── application.yml
│
│── pom.xml
```

---

## 🔐 Security (JWT)
- 🔑 Token-based authentication
- 🛡 Secured APIs using Spring Security
- 🔓 Public access only for authentication endpoints

---

## 🔗 REST API Endpoints

### 🧾 Authentication
- `POST /api/auth/login` → Generate JWT token

### 🏦 Account
- `GET /api/accounts/balance/{accountNo}` → Get account balance

### 🔁 Transaction
- `POST /api/transactions/transfer` → Transfer funds

---

## ⚙️ Setup & Run
1. 📥 Clone or download the project  
2. 🗄 Create MySQL database: `bob_db`  
3. 🔧 Update credentials in `application.yml`  
4. ▶️ Run `BankOfBharatApplication`  
5. 🌐 Server runs on `http://localhost:8080`

---

## 🧪 Testing
- 🧰 Use **Postman** for API testing
- 🔑 Pass JWT token as:
```
Authorization: Bearer <TOKEN>
```

---

## 🌱 Future Enhancements
- 🧩 Microservices architecture
- 🚪 API Gateway + Service Discovery
- 📊 Transaction analytics
- 📘 Swagger / OpenAPI docs
- 🐳 Docker & Kubernetes support
- ⚡ Kafka-based transaction events

---

## 📜 License
📄 **Apache License 2.0**
