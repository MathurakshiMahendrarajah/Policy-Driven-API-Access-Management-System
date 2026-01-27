# 🔐 Policy-Driven API Access Management System

A **Policy-Driven API Access Management System** designed to securely control, monitor, and manage access to APIs using **API keys, policies, and JWT-based authentication**.  
This system enables administrators to define access rules through policies while ensuring clients consume APIs securely and within defined limits.

---

## 📌 Overview

Modern APIs require **fine-grained access control** to ensure security, reliability, and fair usage.  
This project implements a **policy-driven approach** where API access is governed by configurable policies assigned to clients.

The system consists of:
- An **Admin Dashboard** for managing clients, policies, and monitoring usage
- A **Client Interface** for accessing APIs using secure API keys
- A **Backend API** enforcing authentication, authorization, and policy rules

---

## ✨ Key Features

### 👨‍💼 Admin Features
- JWT-based secure admin authentication
- Create and manage API clients
- Enable / Disable client access
- Rotate client API keys securely
- Assign and update access policies
- View and filter API usage logs
- Visualize API usage statistics using charts
- Session persistence using JWT (no re-login if token is valid)

### 👤 Client Features
- API access using unique API keys
- Policy-based access enforcement
- Mandatory authentication for every client session
- View assigned policy and usage details
- Secure API requests using `x-api-key` header

---

---

## 🔐 Authentication & Authorization

### Admin Authentication
- Uses **JWT (JSON Web Tokens)**
- Token stored securely in browser storage
- Automatic session validation on the welcome screen
- Redirects directly to dashboard if token is valid

### Client Authentication
- Uses **API Key–based authentication**
- API key must be provided:
  - As a request parameter
  - As `x-api-key` HTTP header
- Client authentication is required for every session

---

## 📜 Policy-Driven Access Control

- Policies define:
  - Access status (active/inactive)
  - Rate limits
  - API permissions
- Each client is assigned **one policy**
- API requests are validated against the client’s assigned policy
- Policy updates reflect immediately without restarting services

---

## 🖥️ Dashboards

### 🔧 Admin Dashboard
- Client Management
  - Create clients
  - Enable / Disable access
  - Rotate API keys
  - Assign or update policies
- Policy Management
  - View and filter policies
- API Usage Monitoring
  - Filter logs by client, endpoint, status, and date
  - Visual usage analytics with charts

### 👤 Client Interface
- Secure API access using API keys
- View assigned policy details
- Monitor API usage information

---

## 🔌 API Endpoints

### 🔑 Authentication
| Method | Endpoint | Description |
|------|---------|------------|
| POST | `/auth/login` | Admin login |
| POST | `/auth/client` | Client authentication |

### 👥 Client Management
| Method | Endpoint | Description |
|------|---------|------------|
| GET | `/admin/clients` | Retrieve all clients |
| POST | `/admin/clients` | Create new client |
| PATCH | `/admin/clients/{id}/status` | Enable / Disable client |
| PATCH | `/admin/clients/{id}/apikey` | Rotate API key |
| PATCH | `/admin/clients/{id}/policy/{policyId}` | Assign policy |

### 📜 Policy Management
| Method | Endpoint | Description |
|------|---------|------------|
| GET | `/admin/policies` | Retrieve policies |

### 📊 API Usage Logs
| Method | Endpoint | Description |
|------|---------|------------|
| GET | `/admin/usage/search` | Filter API usage logs |

---

## 🔄 Real-Time Updates

- Client status changes reflect instantly
- API key rotation updates the client table immediately
- Policy assignments update without page reload
- All actions are synchronized with the backend

---

## 🧪 How to Run the Project

1. Clone the repository
   ```bash
   git clone https://github.com/MathurakshiMahendrarajah/Policy-Driven-API-Access-Management-System.git
2.	Start the backend server
3.	Open welcome/index.html in a browser
4.	Login as:
    - Admin → JWT authentication
    - Client → API key authentication

---

## 🛠️ Technologies Used
- Frontend: HTML, CSS, JavaScript
- Authentication: JWT, API Key
- Authorization: Policy-based access control
- Visualization: Chart.js
- Backend: RESTful API architecture

---

## 📜 License

This project is developed for academic and demonstration purposes.
