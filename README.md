# HRMS (Human Resource Management System)

## 📌 Overview

This HRMS is a modular system designed to manage employee operations with a focus on **Profile Management**, **Document Management**, and **Time Management**.
It implements **strict role-based access control (RBAC)** where Admin, HR, and Employees have clearly defined responsibilities.

The system uses:

* **Supabase (PostgreSQL)** → Data storage
* **AWS S3 Static Bucket** → Profile photos & documents
* **React** → Frontend UI

---

## 🚀 Modules

### 1️⃣ Profile Management

* Create, update, and view employee profiles
* Upload profile photos and documents (stored in S3)
* Maintain employee details (name, role, contact info)

---

### 2️⃣ Document Management

* Upload & manage employee documents
* Store files securely in AWS S3
* Maintain document metadata in database
* Download & access control

---

### 3️⃣ Time Management

* Employee check-in / check-out
* Attendance tracking
* Leave management
* Work hour reports

---

## 🔐 Role-Based Access Control (RBAC)

### 👑 Admin

* Can create **HR accounts only**
* Cannot directly create employees
* Has full system visibility

---

### 🧑‍💼 HR

* Can create and manage **Employee accounts**
* Manage employee profiles & documents
* Approve/reject leave requests
* View attendance reports

---

### 👨‍💻 Employee

* Can:

  * View & update own profile
  * Upload personal documents
  * Check-in / check-out
  * Apply for leave

---

## 📧 Account Provisioning (Email Automation)

* When an **Admin creates an HR** or an **HR creates an Employee**, the system automatically:

  * Generates a **company email ID** and a **temporary password**
  * Sends these credentials to the user's **personal email address**
* Users can log in using the provided company credentials and are recommended to reset their password after first login

---

## 🛠️ Tech Stack

* **Frontend:** React (with Axios / Fetch API)
* **Backend:** Spring Boot (Java)
* **Database:** Supabase (PostgreSQL)
* **Cloud Storage:** AWS S3 (Static Bucket)
* **Authentication:** JWT
* **Build Tool:** Maven

---

## 🏗️ Architecture

* **React Frontend** → Handles UI & API calls
* **Spring Boot Backend** → Business logic & APIs
* **Supabase** → Stores:

  * Users (Admin / HR / Employee)
  * Profiles
  * Attendance
  * Document metadata
* **AWS S3** → Stores:

  * Profile photos
  * Documents
* **JWT** → Secures communication between frontend & backend

---

## ⚙️ Setup & Installation

### 1. Clone Repository

```bash id="o0c7qu"
git clone https://github.com/Krishnareddygit/BUBBLE-HRMS-PLATFORM.git
cd hrms
```

---

### 2. Backend Setup (Spring Boot)

#### Configure Supabase

```properties id="mt36tt"
spring.datasource.url=jdbc:postgresql://<supabase-host>:5432/postgres
spring.datasource.username=<username>
spring.datasource.password=<password>
spring.jpa.hibernate.ddl-auto=update
```

#### Configure AWS S3

```properties id="8n8r3l"
aws.accessKey=YOUR_ACCESS_KEY
aws.secretKey=YOUR_SECRET_KEY
aws.region=YOUR_REGION
aws.bucketName=YOUR_BUCKET_NAME
```

#### Run Backend

```bash id="5l0kci"
mvn spring-boot:run
```

---

### 3. Frontend Setup (React)

```bash id="k2h4lm"
cd frontend
npm install
npm start
```

---

## 🔑 Authentication Flow

1. User logs in via React UI
2. Backend returns JWT token
3. Token stored in frontend (localStorage/sessionStorage)
4. Token sent in Authorization header for API calls
5. Backend validates token & role
6. Access granted based on RBAC

---

## 📈 Future Enhancements

* Mobile app integration
* Geo-Location attendance

---

## 📄 License

MIT License
