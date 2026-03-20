# API Core Module

## 📌 Overview
The `api-core` module provides a lightweight, reusable API client built using RestAssured.

It is designed to:
- Be framework-independent
- Support generic API operations
- Act as the foundation for higher-level modules like BDD steps

---

## 🚀 Features
- Generic HTTP client
- Supports all HTTP methods (GET, POST, PUT, DELETE, PATCH)
- Minimal configuration
- Easily extensible

---

## 📁 Structure


---

## ⚙️ Usage

### 1. Add Dependency
```xml
<dependency>
    <groupId>com.utility</groupId>
    <artifactId>api-core</artifactId>
    <version>1.0.0</version>
</dependency>


ApiClient client = new ApiClient();

Response response = client.sendRequest(
    "GET",
    "https://reqres.in/api/users/2",
    null
);

System.out.println(response.getStatusCode());